// Galactic Casino pour ordinateur : ouvre la version en ligne, ou la copie intégrée sans internet.
const { app, BrowserWindow, shell } = require('electron');
const path = require('path');

const SITE = 'https://timothee911.github.io/galactic-casino/';
const HOST = 'timothee911.github.io';

function createWindow() {
  const win = new BrowserWindow({
    width: 1280, height: 860, minWidth: 380, minHeight: 600,
    backgroundColor: '#0c1127', autoHideMenuBar: true, title: 'Galactic Casino',
    icon: path.join(__dirname, 'app', 'icons', 'icon-512.png'),
    webPreferences: { contextIsolation: true, sandbox: true }
  });

  // Les liens vers d'autres sites s'ouvrent dans le navigateur.
  win.webContents.setWindowOpenHandler(({ url }) => { shell.openExternal(url); return { action: 'deny' }; });
  win.webContents.on('will-navigate', (e, url) => {
    try {
      const u = new URL(url);
      if (u.protocol === 'file:' || u.host === HOST) return;
    } catch (_) {}
    e.preventDefault(); shell.openExternal(url);
  });

  let fellBack = false;
  win.webContents.on('did-fail-load', (e, code, desc, url, isMain) => {
    if (!isMain || code === -3 || fellBack) return;
    fellBack = true;
    win.loadFile(path.join(__dirname, 'app', 'index.html'));
  });

  win.loadURL(SITE);
}

app.whenReady().then(createWindow);
app.on('window-all-closed', () => app.quit());

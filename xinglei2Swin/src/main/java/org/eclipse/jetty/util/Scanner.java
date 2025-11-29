package org.eclipse.jetty.util;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class Scanner extends AbstractLifeCycle {
    private static final Logger LOG = Log.getLogger(Scanner.class);
    private static int __scannerId = 0;
    private final Map<String, TimeNSize> _currentScan = new HashMap();
    private FilenameFilter _filter;
    private final List<Listener> _listeners = new ArrayList();
    private final Map<String, Notification> _notifications = new HashMap();
    private final Map<String, TimeNSize> _prevScan = new HashMap();
    private boolean _reportDirs = true;
    private boolean _reportExisting = true;
    private volatile boolean _running = false;
    private int _scanCount = 0;
    private int _scanDepth = 0;
    private final List<File> _scanDirs = new ArrayList();
    private int _scanInterval;
    private TimerTask _task;
    private Timer _timer;

    /* renamed from: org.eclipse.jetty.util.Scanner$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$eclipse$jetty$util$Scanner$Notification = new int[Notification.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.eclipse.jetty.util.Scanner.Notification.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$eclipse$jetty$util$Scanner$Notification = r0;
            r0 = $SwitchMap$org$eclipse$jetty$util$Scanner$Notification;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.eclipse.jetty.util.Scanner.Notification.REMOVED;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$eclipse$jetty$util$Scanner$Notification;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.eclipse.jetty.util.Scanner.Notification.CHANGED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$eclipse$jetty$util$Scanner$Notification;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.eclipse.jetty.util.Scanner.Notification.ADDED;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.Scanner.2.<clinit>():void");
        }
    }

    public interface Listener {
    }

    public interface BulkListener extends Listener {
        void filesChanged(List<String> list) throws Exception;
    }

    public interface DiscreteListener extends Listener {
        void fileAdded(String str) throws Exception;

        void fileChanged(String str) throws Exception;

        void fileRemoved(String str) throws Exception;
    }

    public enum Notification {
        ADDED,
        CHANGED,
        REMOVED
    }

    public interface ScanCycleListener extends Listener {
        void scanEnded(int i) throws Exception;

        void scanStarted(int i) throws Exception;
    }

    public interface ScanListener extends Listener {
        void scan();
    }

    static class TimeNSize {
        final long _lastModified;
        final long _size;

        public TimeNSize(long j, long j2) {
            this._lastModified = j;
            this._size = j2;
        }

        public int hashCode() {
            return ((int) this._size) ^ ((int) this._lastModified);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof TimeNSize)) {
                return false;
            }
            TimeNSize timeNSize = (TimeNSize) obj;
            if (timeNSize._lastModified == this._lastModified && timeNSize._size == this._size) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[lm=");
            stringBuilder.append(this._lastModified);
            stringBuilder.append(",s=");
            stringBuilder.append(this._size);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    public int getScanInterval() {
        return this._scanInterval;
    }

    public synchronized void setScanInterval(int i) {
        this._scanInterval = i;
        schedule();
    }

    @Deprecated
    public void setScanDir(File file) {
        this._scanDirs.clear();
        this._scanDirs.add(file);
    }

    @Deprecated
    public File getScanDir() {
        List list = this._scanDirs;
        return list == null ? null : (File) list.get(0);
    }

    public void setScanDirs(List<File> list) {
        this._scanDirs.clear();
        this._scanDirs.addAll(list);
    }

    public synchronized void addScanDir(File file) {
        this._scanDirs.add(file);
    }

    public List<File> getScanDirs() {
        return Collections.unmodifiableList(this._scanDirs);
    }

    public void setRecursive(boolean z) {
        this._scanDepth = z ? true : false;
    }

    public boolean getRecursive() {
        return this._scanDepth == -1;
    }

    public int getScanDepth() {
        return this._scanDepth;
    }

    public void setScanDepth(int i) {
        this._scanDepth = i;
    }

    public void setFilenameFilter(FilenameFilter filenameFilter) {
        this._filter = filenameFilter;
    }

    public FilenameFilter getFilenameFilter() {
        return this._filter;
    }

    public void setReportExistingFilesOnStartup(boolean z) {
        this._reportExisting = z;
    }

    public boolean getReportExistingFilesOnStartup() {
        return this._reportExisting;
    }

    public void setReportDirs(boolean z) {
        this._reportDirs = z;
    }

    public boolean getReportDirs() {
        return this._reportDirs;
    }

    public synchronized void addListener(Listener listener) {
        if (listener != null) {
            this._listeners.add(listener);
        }
    }

    public synchronized void removeListener(Listener listener) {
        if (listener != null) {
            this._listeners.remove(listener);
        }
    }

    public synchronized void doStart() {
        if (!this._running) {
            this._running = true;
            if (this._reportExisting) {
                scan();
                scan();
            } else {
                scanFiles();
                this._prevScan.putAll(this._currentScan);
            }
            schedule();
        }
    }

    public TimerTask newTimerTask() {
        return new TimerTask() {
            public void run() {
                Scanner.this.scan();
            }
        };
    }

    public Timer newTimer() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scanner-");
        int i = __scannerId;
        __scannerId = i + 1;
        stringBuilder.append(i);
        return new Timer(stringBuilder.toString(), true);
    }

    public void schedule() {
        if (this._running) {
            Timer timer = this._timer;
            if (timer != null) {
                timer.cancel();
            }
            TimerTask timerTask = this._task;
            if (timerTask != null) {
                timerTask.cancel();
            }
            if (getScanInterval() > 0) {
                this._timer = newTimer();
                this._task = newTimerTask();
                this._timer.schedule(this._task, ((long) getScanInterval()) * 1010, 1010 * ((long) getScanInterval()));
            }
        }
    }

    public synchronized void doStop() {
        if (this._running) {
            this._running = false;
            if (this._timer != null) {
                this._timer.cancel();
            }
            if (this._task != null) {
                this._task.cancel();
            }
            this._task = null;
            this._timer = null;
        }
    }

    public synchronized void scan() {
        int i = this._scanCount + 1;
        this._scanCount = i;
        reportScanStart(i);
        scanFiles();
        reportDifferences(this._currentScan, this._prevScan);
        this._prevScan.clear();
        this._prevScan.putAll(this._currentScan);
        reportScanEnd(this._scanCount);
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof ScanListener) {
                    ((ScanListener) listener).scan();
                }
            } catch (Throwable e) {
                LOG.warn(e);
            } catch (Throwable e2) {
                LOG.warn(e2);
            }
        }
    }

    public synchronized void scanFiles() {
        if (this._scanDirs != null) {
            this._currentScan.clear();
            for (File file : this._scanDirs) {
                if (file != null && file.exists()) {
                    try {
                        scanFile(file.getCanonicalFile(), this._currentScan, 0);
                    } catch (Throwable e) {
                        LOG.warn("Error scanning files.", e);
                    }
                }
            }
        }
    }

    public synchronized void reportDifferences(Map<String, TimeNSize> map, Map<String, TimeNSize> map2) {
        Notification notification;
        Set hashSet = new HashSet(map2.keySet());
        for (Entry key : map.entrySet()) {
            Entry key2;
            String str = (String) key2.getKey();
            if (!hashSet.contains(str)) {
                Notification notification2 = (Notification) this._notifications.put(str, Notification.ADDED);
                if (notification2 != null) {
                    int i = AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[notification2.ordinal()];
                    if (i == 1 || i == 2) {
                        this._notifications.put(str, Notification.CHANGED);
                    }
                }
            } else if (!((TimeNSize) map2.get(str)).equals(map.get(str))) {
                Notification notification3 = (Notification) this._notifications.put(str, Notification.CHANGED);
                if (notification3 != null) {
                    if (AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[notification3.ordinal()] == 3) {
                        this._notifications.put(str, Notification.ADDED);
                    }
                }
            }
        }
        for (String str2 : map2.keySet()) {
            if (!map.containsKey(str2)) {
                notification = (Notification) this._notifications.put(str2, Notification.REMOVED);
                if (notification != null) {
                    if (AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[notification.ordinal()] == 3) {
                        this._notifications.remove(str2);
                    }
                }
            }
        }
        if (LOG.isDebugEnabled()) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("scanned ");
            stringBuilder.append(this._scanDirs);
            stringBuilder.append(": ");
            stringBuilder.append(this._notifications);
            logger.debug(stringBuilder.toString(), new Object[0]);
        }
        List arrayList = new ArrayList();
        Iterator it = this._notifications.entrySet().iterator();
        while (it.hasNext()) {
            key2 = (Entry) it.next();
            String str3 = (String) key2.getKey();
            if (map2.containsKey(str3)) {
                if (!((TimeNSize) map2.get(str3)).equals(map.get(str3))) {
                }
            } else if (map.containsKey(str3)) {
            }
            notification = (Notification) key2.getValue();
            it.remove();
            arrayList.add(str3);
            int i2 = AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[notification.ordinal()];
            if (i2 == 1) {
                reportRemoval(str3);
            } else if (i2 == 2) {
                reportChange(str3);
            } else if (i2 == 3) {
                reportAddition(str3);
            }
        }
        if (arrayList.isEmpty() == null) {
            reportBulkChanges(arrayList);
        }
    }

    private void scanFile(File file, Map<String, TimeNSize> map, int i) {
        try {
            if (file.exists()) {
                if ((file.isFile() || (i > 0 && this._reportDirs && file.isDirectory())) && (this._filter == null || (this._filter != null && this._filter.accept(file.getParentFile(), file.getName())))) {
                    map.put(file.getCanonicalPath(), new TimeNSize(file.lastModified(), file.length()));
                }
                if (file.isDirectory() && (i < this._scanDepth || this._scanDepth == -1 || this._scanDirs.contains(file))) {
                    File[] listFiles = file.listFiles();
                    int i2 = 0;
                    if (listFiles != null) {
                        while (i2 < listFiles.length) {
                            scanFile(listFiles[i2], map, i + 1);
                            i2++;
                        }
                    } else {
                        LOG.warn("Error listing files in directory {}", new Object[]{file});
                    }
                }
            }
        } catch (File file2) {
            LOG.warn("Error scanning watched files", file2);
        }
    }

    private void warn(Object obj, String str, Throwable th) {
        Logger logger = LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(obj);
        stringBuilder.append(" failed on '");
        stringBuilder.append(str);
        logger.warn(stringBuilder.toString(), th);
    }

    private void reportAddition(String str) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof DiscreteListener) {
                    ((DiscreteListener) listener).fileAdded(str);
                }
            } catch (Throwable e) {
                warn(listener, str, e);
            } catch (Throwable e2) {
                warn(listener, str, e2);
            }
        }
    }

    private void reportRemoval(String str) {
        for (Object next : this._listeners) {
            try {
                if (next instanceof DiscreteListener) {
                    ((DiscreteListener) next).fileRemoved(str);
                }
            } catch (Throwable e) {
                warn(next, str, e);
            } catch (Throwable e2) {
                warn(next, str, e2);
            }
        }
    }

    private void reportChange(String str) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof DiscreteListener) {
                    ((DiscreteListener) listener).fileChanged(str);
                }
            } catch (Throwable e) {
                warn(listener, str, e);
            } catch (Throwable e2) {
                warn(listener, str, e2);
            }
        }
    }

    private void reportBulkChanges(List<String> list) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof BulkListener) {
                    ((BulkListener) listener).filesChanged(list);
                }
            } catch (Throwable e) {
                warn(listener, list.toString(), e);
            } catch (Throwable e2) {
                warn(listener, list.toString(), e2);
            }
        }
    }

    private void reportScanStart(int i) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof ScanCycleListener) {
                    ((ScanCycleListener) listener).scanStarted(i);
                }
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(listener);
                stringBuilder.append(" failed on scan start for cycle ");
                stringBuilder.append(i);
                logger.warn(stringBuilder.toString(), e);
            }
        }
    }

    private void reportScanEnd(int i) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof ScanCycleListener) {
                    ((ScanCycleListener) listener).scanEnded(i);
                }
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(listener);
                stringBuilder.append(" failed on scan end for cycle ");
                stringBuilder.append(i);
                logger.warn(stringBuilder.toString(), e);
            }
        }
    }
}

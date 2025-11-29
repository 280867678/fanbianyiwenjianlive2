package org.eclipse.jetty.util;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes5.dex */
public class Scanner extends AbstractLifeCycle {
    private static final Logger LOG = Log.getLogger(Scanner.class);
    private static int __scannerId = 0;
    private FilenameFilter _filter;
    private int _scanInterval;
    private TimerTask _task;
    private Timer _timer;
    private int _scanCount = 0;
    private final List<Listener> _listeners = new ArrayList();
    private final Map<String, TimeNSize> _prevScan = new HashMap();
    private final Map<String, TimeNSize> _currentScan = new HashMap();
    private final List<File> _scanDirs = new ArrayList();
    private volatile boolean _running = false;
    private boolean _reportExisting = true;
    private boolean _reportDirs = true;
    private int _scanDepth = 0;
    private final Map<String, Notification> _notifications = new HashMap();

    /* loaded from: classes5.dex */
    public interface BulkListener extends Listener {
        void filesChanged(List<String> list) throws Exception;
    }

    /* loaded from: classes5.dex */
    public interface DiscreteListener extends Listener {
        void fileAdded(String str) throws Exception;

        void fileChanged(String str) throws Exception;

        void fileRemoved(String str) throws Exception;
    }

    /* loaded from: classes5.dex */
    public interface Listener {
    }

    /* loaded from: classes5.dex */
    public enum Notification {
        ADDED,
        CHANGED,
        REMOVED
    }

    /* loaded from: classes5.dex */
    public interface ScanCycleListener extends Listener {
        void scanEnded(int i) throws Exception;

        void scanStarted(int i) throws Exception;
    }

    /* loaded from: classes5.dex */
    public interface ScanListener extends Listener {
        void scan();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class TimeNSize {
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
            if (obj instanceof TimeNSize) {
                TimeNSize timeNSize = (TimeNSize) obj;
                return timeNSize._lastModified == this._lastModified && timeNSize._size == this._size;
            }
            return false;
        }

        public String toString() {
            return "[lm=" + this._lastModified + ",s=" + this._size + "]";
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
        List<File> list = this._scanDirs;
        if (list == null) {
            return null;
        }
        return list.get(0);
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
        this._scanDepth = z ? -1 : 0;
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
        if (listener == null) {
            return;
        }
        this._listeners.add(listener);
    }

    public synchronized void removeListener(Listener listener) {
        if (listener == null) {
            return;
        }
        this._listeners.remove(listener);
    }

    @Override // org.eclipse.jetty.util.component.AbstractLifeCycle
    public synchronized void doStart() {
        if (this._running) {
            return;
        }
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

    public TimerTask newTimerTask() {
        return new TimerTask() { // from class: org.eclipse.jetty.util.Scanner.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Scanner.this.scan();
            }
        };
    }

    public Timer newTimer() {
        StringBuilder sb = new StringBuilder();
        sb.append("Scanner-");
        int i = __scannerId;
        __scannerId = i + 1;
        sb.append(i);
        return new Timer(sb.toString(), true);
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
            if (getScanInterval() <= 0) {
                return;
            }
            this._timer = newTimer();
            TimerTask newTimerTask = newTimerTask();
            this._task = newTimerTask;
            this._timer.schedule(newTimerTask, getScanInterval() * 1010, 1010 * getScanInterval());
        }
    }

    @Override // org.eclipse.jetty.util.component.AbstractLifeCycle
    public synchronized void doStop() {
        if (this._running) {
            this._running = false;
            Timer timer = this._timer;
            if (timer != null) {
                timer.cancel();
            }
            TimerTask timerTask = this._task;
            if (timerTask != null) {
                timerTask.cancel();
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
            } catch (Error e) {
                LOG.warn(e);
            } catch (Exception e2) {
                LOG.warn(e2);
            }
        }
    }

    public synchronized void scanFiles() {
        if (this._scanDirs == null) {
            return;
        }
        this._currentScan.clear();
        for (File file : this._scanDirs) {
            if (file != null && file.exists()) {
                try {
                    scanFile(file.getCanonicalFile(), this._currentScan, 0);
                } catch (IOException e) {
                    LOG.warn("Error scanning files.", e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0134 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void reportDifferences(Map<String, TimeNSize> map, Map<String, TimeNSize> map2) {
        int i;
        Notification put;
        int i2;
        Notification put2;
        HashSet hashSet = new HashSet(map2.keySet());
        for (Map.Entry<String, TimeNSize> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!hashSet.contains(key)) {
                Notification put3 = this._notifications.put(key, Notification.ADDED);
                if (put3 != null && ((i2 = AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[put3.ordinal()]) == 1 || i2 == 2)) {
                    this._notifications.put(key, Notification.CHANGED);
                }
            } else if (!map2.get(key).equals(map.get(key)) && (put2 = this._notifications.put(key, Notification.CHANGED)) != null && AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[put2.ordinal()] == 3) {
                this._notifications.put(key, Notification.ADDED);
            }
        }
        for (String str : map2.keySet()) {
            if (!map.containsKey(str) && (put = this._notifications.put(str, Notification.REMOVED)) != null && AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[put.ordinal()] == 3) {
                this._notifications.remove(str);
            }
        }
        Logger logger = LOG;
        if (logger.isDebugEnabled()) {
            logger.debug("scanned " + this._scanDirs + ": " + this._notifications, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Notification>> it = this._notifications.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Notification> next = it.next();
            String key2 = next.getKey();
            if (map2.containsKey(key2)) {
                if (map2.get(key2).equals(map.get(key2))) {
                    it.remove();
                    arrayList.add(key2);
                    i = AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[next.getValue().ordinal()];
                    if (i != 1) {
                        reportRemoval(key2);
                    } else if (i == 2) {
                        reportChange(key2);
                    } else if (i == 3) {
                        reportAddition(key2);
                    }
                }
            } else if (!map.containsKey(key2)) {
                it.remove();
                arrayList.add(key2);
                i = AnonymousClass2.$SwitchMap$org$eclipse$jetty$util$Scanner$Notification[next.getValue().ordinal()];
                if (i != 1) {
                }
            }
        }
        if (!arrayList.isEmpty()) {
            reportBulkChanges(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.util.Scanner$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$eclipse$jetty$util$Scanner$Notification;

        static {
            int[] iArr = new int[Notification.values().length];
            $SwitchMap$org$eclipse$jetty$util$Scanner$Notification = iArr;
            try {
                iArr[Notification.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$eclipse$jetty$util$Scanner$Notification[Notification.CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$eclipse$jetty$util$Scanner$Notification[Notification.ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void scanFile(File file, Map<String, TimeNSize> map, int i) {
        FilenameFilter filenameFilter;
        try {
            if (!file.exists()) {
                return;
            }
            if ((file.isFile() || (i > 0 && this._reportDirs && file.isDirectory())) && ((filenameFilter = this._filter) == null || (filenameFilter != null && filenameFilter.accept(file.getParentFile(), file.getName())))) {
                map.put(file.getCanonicalPath(), new TimeNSize(file.lastModified(), file.length()));
            }
            if (!file.isDirectory()) {
                return;
            }
            int i2 = this._scanDepth;
            if (i >= i2 && i2 != -1 && !this._scanDirs.contains(file)) {
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    scanFile(file2, map, i + 1);
                }
                return;
            }
            LOG.warn("Error listing files in directory {}", file);
        } catch (IOException e) {
            LOG.warn("Error scanning watched files", e);
        }
    }

    private void warn(Object obj, String str, Throwable th) {
        Logger logger = LOG;
        logger.warn(obj + " failed on '" + str, th);
    }

    private void reportAddition(String str) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof DiscreteListener) {
                    ((DiscreteListener) listener).fileAdded(str);
                }
            } catch (Error e) {
                warn(listener, str, e);
            } catch (Exception e2) {
                warn(listener, str, e2);
            }
        }
    }

    private void reportRemoval(String str) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof DiscreteListener) {
                    ((DiscreteListener) listener).fileRemoved(str);
                }
            } catch (Error e) {
                warn(listener, str, e);
            } catch (Exception e2) {
                warn(listener, str, e2);
            }
        }
    }

    private void reportChange(String str) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof DiscreteListener) {
                    ((DiscreteListener) listener).fileChanged(str);
                }
            } catch (Error e) {
                warn(listener, str, e);
            } catch (Exception e2) {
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
            } catch (Error e) {
                warn(listener, list.toString(), e);
            } catch (Exception e2) {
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
            } catch (Exception e) {
                Logger logger = LOG;
                logger.warn(listener + " failed on scan start for cycle " + i, e);
            }
        }
    }

    private void reportScanEnd(int i) {
        for (Listener listener : this._listeners) {
            try {
                if (listener instanceof ScanCycleListener) {
                    ((ScanCycleListener) listener).scanEnded(i);
                }
            } catch (Exception e) {
                Logger logger = LOG;
                logger.warn(listener + " failed on scan end for cycle " + i, e);
            }
        }
    }
}

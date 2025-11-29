package com.lody.virtual.server.p370am;

import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.ConditionVariable;
import android.os.IInterface;
import com.lody.virtual.client.IVClient;
import com.lody.virtual.p369os.VUserHandle;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.lody.virtual.server.am.ProcessRecord */
/* loaded from: classes2.dex */
public final class ProcessRecord extends Binder implements Comparable<ProcessRecord> {
    public IInterface appThread;
    public IVClient client;
    public boolean doneExecuting;
    public final ApplicationInfo info;
    public int pid;
    public int priority;
    public final String processName;
    public int userId;
    public int vpid;
    public int vuid;
    public final ConditionVariable lock = new ConditionVariable();
    public final Set<String> pkgList = new HashSet();

    public ProcessRecord(ApplicationInfo applicationInfo, String str, int i, int i2) {
        this.info = applicationInfo;
        this.vuid = i;
        this.vpid = i2;
        this.userId = VUserHandle.getUserId(i);
        this.processName = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProcessRecord.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.processName, ((ProcessRecord) obj).processName);
    }

    public int compareTo(ProcessRecord processRecord) {
        return this.priority - processRecord.priority;
    }
}

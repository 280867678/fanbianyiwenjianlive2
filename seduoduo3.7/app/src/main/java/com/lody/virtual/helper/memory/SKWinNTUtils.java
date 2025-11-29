package com.lody.virtual.helper.memory;

import java.io.File;

/* loaded from: classes2.dex */
public class SKWinNTUtils {
    public static final int MEM_COALESCE_PLACEHOLDERS = 1;
    public static final int MEM_COMMIT = 4096;
    public static final int MEM_DECOMMIT = 16384;
    public static final int MEM_LARGE_PAGES = 536870912;
    public static final int MEM_PHYSICAL = 4194304;
    public static final int MEM_PRESERVE_PLACEHOLDER = 2;
    public static final int MEM_RELEASE = 32768;
    public static final int MEM_RESERVE = 8192;
    public static final int MEM_RESET = 524288;
    public static final int MEM_RESET_UNDO = 16777216;
    public static final int MEM_TOP_DOWN = 1048576;
    public int VMOfferPriorityNormal = 8192;

    /* loaded from: classes2.dex */
    public static class ntHelpUtils {
        public static native long File2HFILE(File file);

        public static native int linuxPid2VProcessId(int i);
    }

    public static native void CopyMemory(long j, long j2, long j3);

    public static native long CreateFileA(long j, int i, int i2, long j2, int i3, int i4, long j3);

    public static native long CreateFileMappingW(long j, long j2, int i, int i2, int i3, long j3);

    public static native int CreateProcessAsUserW(long j, long j2, long j3, long j4, long j5, int i, int i2, long j6, long j7, long j8, long j9);

    public static native long CreateRemoteThreadEx(long j, long j2, long j3, long j4, long j5, int i, long j6, long j7);

    public static native int FlushViewOfFile(long j, long j2);

    public static native long GetCurrentProcess();

    public static native int GetThreadContext(long j, long j2);

    public static native long MapViewOfFile(long j, int i, int i2, int i3, long j2);

    public static native int OfferVirtualMemory(long j, long j2, long j3);

    public static native long OpenFileMappingW(int i, int i2, long j);

    public static native long OpenProcess(int i, int i2, int i3);

    public static native long OpenThread(int i, int i2, int i3);

    public static native int QueueUserAPC(long j, long j2, long j3);

    public static native int ResumeThread(long j);

    public static native int SuspendThread(long j);

    public static native int SwitchToThread();

    public static native int TerminateProcess(long j, int i);

    public static native int TlsAlloc();

    public static native int TlsFree(int i);

    public static native boolean UnmapViewOfFile(long j);

    public static native long VirtualAllocEx(long j, long j2, long j3, int i, int i2);

    public static native long VirtualFreeEx(long j, long j2, long j3, int i);

    public static native boolean VirtualProtectEx(long j, long j2, long j3, int i, long j4);

    public static native long VirtualQueryEx(long j, long j2, long j3, long j4);

    public static native boolean WriteProcessMemory(long j, long j2, long j3, long j4, long j5);
}

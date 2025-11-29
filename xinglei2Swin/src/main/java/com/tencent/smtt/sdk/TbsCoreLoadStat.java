package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

public class TbsCoreLoadStat {
    private static TbsCoreLoadStat d = null;
    public static volatile int mLoadErrorCode = -1;
    private TbsSequenceQueue a = null;
    private boolean b = false;
    private final int c = 3;

    public class TbsSequenceQueue {
        final /* synthetic */ TbsCoreLoadStat a;
        private int b;
        private int c;
        private int[] d;
        private int e;
        private int f;

        public TbsSequenceQueue(TbsCoreLoadStat tbsCoreLoadStat) {
            this.a = tbsCoreLoadStat;
            this.b = 10;
            this.e = 0;
            this.f = 0;
            this.c = this.b;
            this.d = new int[this.c];
        }

        public TbsSequenceQueue(TbsCoreLoadStat tbsCoreLoadStat, int i, int i2) {
            this.a = tbsCoreLoadStat;
            this.b = 10;
            this.e = 0;
            this.f = 0;
            this.c = i2;
            this.d = new int[this.c];
            this.d[0] = i;
            this.f++;
        }

        public void add(int i) {
            int i2 = this.f;
            if (i2 <= this.c - 1) {
                int[] iArr = this.d;
                this.f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.d, 0);
            this.e = 0;
            this.f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.d[this.e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f == this.e;
        }

        public int length() {
            return this.f - this.e;
        }

        public int remove() {
            if (empty()) {
                throw new IndexOutOfBoundsException("sequeue is null");
            }
            int[] iArr = this.d;
            int i = this.e;
            int i2 = iArr[i];
            this.e = i + 1;
            iArr[i] = 0;
            return i2;
        }

        public String toString() {
            if (empty()) {
                return "";
            }
            int i;
            StringBuilder stringBuilder = new StringBuilder("[");
            for (i = this.e; i < this.f; i++) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(String.valueOf(this.d[i]));
                stringBuilder2.append(",");
                stringBuilder.append(stringBuilder2.toString());
            }
            i = stringBuilder.length();
            stringBuilder = stringBuilder.delete(i - 1, i);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    private TbsCoreLoadStat() {
    }

    public static TbsCoreLoadStat getInstance() {
        if (d == null) {
            d = new TbsCoreLoadStat();
        }
        return d;
    }

    void a() {
        TbsSequenceQueue tbsSequenceQueue = this.a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.b = false;
    }

    void a(Context context, int i) {
        a(context, i, null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(i);
        TbsLog.e(TbsListener.tag_load_error, stringBuilder.toString());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    synchronized void a(android.content.Context r6, int r7, java.lang.Throwable r8) {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = mLoadErrorCode;	 Catch:{ all -> 0x006b }
        r1 = -1;
        if (r0 != r1) goto L_0x0047;
    L_0x0006:
        mLoadErrorCode = r7;	 Catch:{ all -> 0x006b }
        r0 = 998; // 0x3e6 float:1.398E-42 double:4.93E-321;
        r1 = "code=%d,desc=%s";
        r2 = 2;
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x006b }
        r3 = 0;
        r4 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x006b }
        r2[r3] = r4;	 Catch:{ all -> 0x006b }
        r3 = 1;
        r4 = java.lang.String.valueOf(r8);	 Catch:{ all -> 0x006b }
        r2[r3] = r4;	 Catch:{ all -> 0x006b }
        com.tencent.smtt.utils.TbsLog.addLog(r0, r1, r2);	 Catch:{ all -> 0x006b }
        if (r8 == 0) goto L_0x002a;
    L_0x0022:
        r6 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r6);	 Catch:{ all -> 0x006b }
        r6.setLoadErrorCode(r7, r8);	 Catch:{ all -> 0x006b }
        goto L_0x0045;
    L_0x002a:
        r6 = "TbsCoreLoadStat";
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006b }
        r8.<init>();	 Catch:{ all -> 0x006b }
        r0 = "setLoadErrorCode :: error is null with errorCode: ";
        r8.append(r0);	 Catch:{ all -> 0x006b }
        r8.append(r7);	 Catch:{ all -> 0x006b }
        r7 = "; Check & correct it!";
        r8.append(r7);	 Catch:{ all -> 0x006b }
        r7 = r8.toString();	 Catch:{ all -> 0x006b }
        com.tencent.smtt.utils.TbsLog.e(r6, r7);	 Catch:{ all -> 0x006b }
    L_0x0045:
        monitor-exit(r5);
        return;
    L_0x0047:
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x006b }
        r8 = "setLoadErrorCode :: error(";
        r6.<init>(r8);	 Catch:{ all -> 0x006b }
        r8 = mLoadErrorCode;	 Catch:{ all -> 0x006b }
        r6.append(r8);	 Catch:{ all -> 0x006b }
        r8 = ") was already reported; ";
        r6.append(r8);	 Catch:{ all -> 0x006b }
        r6.append(r7);	 Catch:{ all -> 0x006b }
        r7 = " is duplicated. Try to remove it!";
        r6.append(r7);	 Catch:{ all -> 0x006b }
        r7 = "TbsCoreLoadStat";
        r6 = r6.toString();	 Catch:{ all -> 0x006b }
        com.tencent.smtt.utils.TbsLog.w(r7, r6);	 Catch:{ all -> 0x006b }
        monitor-exit(r5);
        return;
    L_0x006b:
        r6 = move-exception;
        monitor-exit(r5);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsCoreLoadStat.a(android.content.Context, int, java.lang.Throwable):void");
    }
}

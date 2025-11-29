package com.tencent.smtt.sdk;

import android.content.Context;
import com.seven.movie.commonres.utils.CommonUtils;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class TbsCoreLoadStat {

    /* renamed from: d */
    private static TbsCoreLoadStat f3471d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    private TbsSequenceQueue f3472a = null;

    /* renamed from: b */
    private boolean f3473b = false;

    /* renamed from: c */
    private final int f3474c = 3;

    /* loaded from: classes9.dex */
    public class TbsSequenceQueue {

        /* renamed from: b */
        private int f3476b;

        /* renamed from: c */
        private int f3477c;

        /* renamed from: d */
        private int[] f3478d;

        /* renamed from: e */
        private int f3479e;

        /* renamed from: f */
        private int f3480f;

        public TbsSequenceQueue() {
            this.f3476b = 10;
            this.f3479e = 0;
            this.f3480f = 0;
            this.f3477c = this.f3476b;
            this.f3478d = new int[this.f3477c];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f3476b = 10;
            this.f3479e = 0;
            this.f3480f = 0;
            this.f3477c = i2;
            this.f3478d = new int[this.f3477c];
            this.f3478d[0] = i;
            this.f3480f++;
        }

        public void add(int i) {
            int i2 = this.f3480f;
            if (i2 <= this.f3477c - 1) {
                int[] iArr = this.f3478d;
                this.f3480f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f3478d, 0);
            this.f3479e = 0;
            this.f3480f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f3478d[this.f3479e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f3480f == this.f3479e;
        }

        public int length() {
            return this.f3480f - this.f3479e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f3478d;
                int i = this.f3479e;
                int i2 = iArr[i];
                this.f3479e = i + 1;
                iArr[i] = 0;
                return i2;
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public String toString() {
            if (empty()) {
                return "";
            }
            StringBuilder sb = new StringBuilder("[");
            for (int i = this.f3479e; i < this.f3480f; i++) {
                sb.append(String.valueOf(this.f3478d[i]) + CommonUtils.COMMA_STR);
            }
            int length = sb.length();
            StringBuilder delete = sb.delete(length - 1, length);
            delete.append("]");
            return delete.toString();
        }
    }

    private TbsCoreLoadStat() {
    }

    public static TbsCoreLoadStat getInstance() {
        if (f3471d == null) {
            f3471d = new TbsCoreLoadStat();
        }
        return f3471d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1019a() {
        TbsSequenceQueue tbsSequenceQueue = this.f3472a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f3473b = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1018a(Context context, int i) {
        m1017a(context, i, null);
        TbsLog.m396e(TbsListener.tag_load_error, "" + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1017a(Context context, int i, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
            } else {
                TbsLog.m396e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i + "; Check & correct it!");
            }
            return;
        }
        TbsLog.m389w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i + " is duplicated. Try to remove it!");
    }
}

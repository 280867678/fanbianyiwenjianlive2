package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

public class TbsCoreLoadStat {

    /* renamed from: d */
    private static TbsCoreLoadStat f2221d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    private TbsSequenceQueue f2222a = null;

    /* renamed from: b */
    private boolean f2223b = false;

    /* renamed from: c */
    private final int f2224c = 3;

    public class TbsSequenceQueue {

        /* renamed from: b */
        private int f2226b;

        /* renamed from: c */
        private int f2227c;

        /* renamed from: d */
        private int[] f2228d;

        /* renamed from: e */
        private int f2229e;

        /* renamed from: f */
        private int f2230f;

        public TbsSequenceQueue() {
            this.f2226b = 10;
            this.f2229e = 0;
            this.f2230f = 0;
            this.f2227c = this.f2226b;
            this.f2228d = new int[this.f2227c];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f2226b = 10;
            this.f2229e = 0;
            this.f2230f = 0;
            this.f2227c = i2;
            this.f2228d = new int[this.f2227c];
            this.f2228d[0] = i;
            this.f2230f++;
        }

        public void add(int i) {
            int i2 = this.f2230f;
            if (i2 <= this.f2227c - 1) {
                int[] iArr = this.f2228d;
                this.f2230f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f2228d, 0);
            this.f2229e = 0;
            this.f2230f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f2228d[this.f2229e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f2230f == this.f2229e;
        }

        public int length() {
            return this.f2230f - this.f2229e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f2228d;
                int i = this.f2229e;
                int i2 = iArr[i];
                this.f2229e = i + 1;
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
            for (int i = this.f2229e; i < this.f2230f; i++) {
                sb.append(String.valueOf(this.f2228d[i]) + ",");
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
        if (f2221d == null) {
            f2221d = new TbsCoreLoadStat();
        }
        return f2221d;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo51749a() {
        TbsSequenceQueue tbsSequenceQueue = this.f2222a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f2223b = false;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo51750a(Context context, int i) {
        mo51751a(context, i, null);
        TbsLog.m2973e(TbsListener.tag_load_error, "" + i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void mo51751a(Context context, int i, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
            } else {
                TbsLog.m2973e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i + "; Check & correct it!");
            }
            return;
        }
        TbsLog.m2980w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i + " is duplicated. Try to remove it!");
    }
}

package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class TbsCoreLoadStat {

    /* renamed from: d */
    private static TbsCoreLoadStat f45928d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    private TbsSequenceQueue f45929a = null;

    /* renamed from: b */
    private boolean f45930b = false;

    /* renamed from: c */
    private final int f45931c = 3;

    /* loaded from: classes3.dex */
    public class TbsSequenceQueue {

        /* renamed from: b */
        private int f45933b;

        /* renamed from: c */
        private int f45934c;

        /* renamed from: d */
        private int[] f45935d;

        /* renamed from: e */
        private int f45936e;

        /* renamed from: f */
        private int f45937f;

        public TbsSequenceQueue() {
            this.f45933b = 10;
            this.f45936e = 0;
            this.f45937f = 0;
            this.f45934c = this.f45933b;
            this.f45935d = new int[this.f45934c];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f45933b = 10;
            this.f45936e = 0;
            this.f45937f = 0;
            this.f45934c = i2;
            this.f45935d = new int[this.f45934c];
            this.f45935d[0] = i;
            this.f45937f++;
        }

        public void add(int i) {
            int i2 = this.f45937f;
            if (i2 <= this.f45934c - 1) {
                int[] iArr = this.f45935d;
                this.f45937f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f45935d, 0);
            this.f45936e = 0;
            this.f45937f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f45935d[this.f45936e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f45937f == this.f45936e;
        }

        public int length() {
            return this.f45937f - this.f45936e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f45935d;
                int i = this.f45936e;
                int i2 = iArr[i];
                this.f45936e = i + 1;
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
            for (int i = this.f45936e; i < this.f45937f; i++) {
                sb.append(String.valueOf(this.f45935d[i]) + C16737c.f52602r);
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
        if (f45928d == null) {
            f45928d = new TbsCoreLoadStat();
        }
        return f45928d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27220a() {
        TbsSequenceQueue tbsSequenceQueue = this.f45929a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f45930b = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27219a(Context context, int i) {
        m27218a(context, i, null);
        TbsLog.m26597e(TbsListener.tag_load_error, "" + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m27218a(Context context, int i, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
            } else {
                TbsLog.m26597e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i + "; Check & correct it!");
            }
            return;
        }
        TbsLog.m26590w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i + " is duplicated. Try to remove it!");
    }
}

package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class TbsCoreLoadStat {

    /* renamed from: d */
    public static TbsCoreLoadStat f10876d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    public TbsSequenceQueue f10877a = null;

    /* renamed from: b */
    public boolean f10878b = false;

    /* renamed from: c */
    public final int f10879c = 3;

    /* loaded from: classes2.dex */
    public class TbsSequenceQueue {

        /* renamed from: b */
        public int f10881b;

        /* renamed from: c */
        public int f10882c;

        /* renamed from: d */
        public int[] f10883d;

        /* renamed from: e */
        public int f10884e;

        /* renamed from: f */
        public int f10885f;

        public TbsSequenceQueue() {
            this.f10881b = 10;
            this.f10884e = 0;
            this.f10885f = 0;
            this.f10882c = this.f10881b;
            this.f10883d = new int[this.f10882c];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f10881b = 10;
            this.f10884e = 0;
            this.f10885f = 0;
            this.f10882c = i2;
            this.f10883d = new int[this.f10882c];
            this.f10883d[0] = i;
            this.f10885f++;
        }

        public void add(int i) {
            int i2 = this.f10885f;
            if (i2 <= this.f10882c - 1) {
                int[] iArr = this.f10883d;
                this.f10885f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f10883d, 0);
            this.f10884e = 0;
            this.f10885f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f10883d[this.f10884e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f10885f == this.f10884e;
        }

        public int length() {
            return this.f10885f - this.f10884e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f10883d;
                int i = this.f10884e;
                int i2 = iArr[i];
                this.f10884e = i + 1;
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
            for (int i = this.f10884e; i < this.f10885f; i++) {
                sb.append(String.valueOf(this.f10883d[i]) + ",");
            }
            int length = sb.length();
            StringBuilder delete = sb.delete(length - 1, length);
            delete.append("]");
            return delete.toString();
        }
    }

    public static TbsCoreLoadStat getInstance() {
        if (f10876d == null) {
            f10876d = new TbsCoreLoadStat();
        }
        return f10876d;
    }

    /* renamed from: a */
    public void m11959a() {
        TbsSequenceQueue tbsSequenceQueue = this.f10877a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f10878b = false;
    }

    /* renamed from: a */
    public void m11958a(Context context, int i) {
        m11957a(context, i, null);
        TbsLog.m11336e(TbsListener.tag_load_error, "" + i);
    }

    /* renamed from: a */
    public synchronized void m11957a(Context context, int i, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
            } else {
                TbsLog.m11336e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i + "; Check & correct it!");
            }
            return;
        }
        TbsLog.m11329w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i + " is duplicated. Try to remove it!");
    }
}

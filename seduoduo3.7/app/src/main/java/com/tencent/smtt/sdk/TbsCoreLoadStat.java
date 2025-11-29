package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class TbsCoreLoadStat {

    /* renamed from: d */
    public static TbsCoreLoadStat f33292d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    public TbsSequenceQueue f33293a = null;

    /* renamed from: b */
    public boolean f33294b = false;

    /* renamed from: c */
    public final int f33295c = 3;

    /* loaded from: classes2.dex */
    public class TbsSequenceQueue {

        /* renamed from: b */
        public int f33297b;

        /* renamed from: c */
        public int f33298c;

        /* renamed from: d */
        public int[] f33299d;

        /* renamed from: e */
        public int f33300e;

        /* renamed from: f */
        public int f33301f;

        public TbsSequenceQueue() {
            this.f33297b = 10;
            this.f33300e = 0;
            this.f33301f = 0;
            this.f33298c = this.f33297b;
            this.f33299d = new int[this.f33298c];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f33297b = 10;
            this.f33300e = 0;
            this.f33301f = 0;
            this.f33298c = i2;
            this.f33299d = new int[this.f33298c];
            this.f33299d[0] = i;
            this.f33301f++;
        }

        public void add(int i) {
            int i2 = this.f33301f;
            if (i2 <= this.f33298c - 1) {
                int[] iArr = this.f33299d;
                this.f33301f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f33299d, 0);
            this.f33300e = 0;
            this.f33301f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f33299d[this.f33300e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f33301f == this.f33300e;
        }

        public int length() {
            return this.f33301f - this.f33300e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f33299d;
                int i = this.f33300e;
                int i2 = iArr[i];
                this.f33300e = i + 1;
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
            for (int i = this.f33300e; i < this.f33301f; i++) {
                sb.append(String.valueOf(this.f33299d[i]) + ",");
            }
            int length = sb.length();
            StringBuilder delete = sb.delete(length - 1, length);
            delete.append("]");
            return delete.toString();
        }
    }

    public static TbsCoreLoadStat getInstance() {
        if (f33292d == null) {
            f33292d = new TbsCoreLoadStat();
        }
        return f33292d;
    }

    /* renamed from: a */
    public void m8180a() {
        TbsSequenceQueue tbsSequenceQueue = this.f33293a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f33294b = false;
    }

    /* renamed from: a */
    public void m8179a(Context context, int i) {
        m8178a(context, i, null);
        TbsLog.m7614e(TbsListener.tag_load_error, "" + i);
    }

    /* renamed from: a */
    public synchronized void m8178a(Context context, int i, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
            } else {
                TbsLog.m7614e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i + "; Check & correct it!");
            }
            return;
        }
        TbsLog.m7608w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i + " is duplicated. Try to remove it!");
    }
}

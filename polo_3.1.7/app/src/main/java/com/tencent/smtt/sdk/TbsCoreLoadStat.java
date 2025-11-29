package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class TbsCoreLoadStat {

    /* renamed from: d  reason: collision with root package name */
    public static TbsCoreLoadStat f6834d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a  reason: collision with root package name */
    public TbsSequenceQueue f6835a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6836b = false;

    /* renamed from: c  reason: collision with root package name */
    public final int f6837c = 3;

    /* loaded from: classes2.dex */
    public class TbsSequenceQueue {

        /* renamed from: b  reason: collision with root package name */
        public int f6839b;

        /* renamed from: c  reason: collision with root package name */
        public int f6840c;

        /* renamed from: d  reason: collision with root package name */
        public int[] f6841d;

        /* renamed from: e  reason: collision with root package name */
        public int f6842e;

        /* renamed from: f  reason: collision with root package name */
        public int f6843f;

        public TbsSequenceQueue() {
            this.f6839b = 10;
            this.f6842e = 0;
            this.f6843f = 0;
            this.f6840c = this.f6839b;
            this.f6841d = new int[this.f6840c];
        }

        public TbsSequenceQueue(int i2, int i3) {
            this.f6839b = 10;
            this.f6842e = 0;
            this.f6843f = 0;
            this.f6840c = i3;
            this.f6841d = new int[this.f6840c];
            this.f6841d[0] = i2;
            this.f6843f++;
        }

        public void add(int i2) {
            int i3 = this.f6843f;
            if (i3 <= this.f6840c - 1) {
                int[] iArr = this.f6841d;
                this.f6843f = i3 + 1;
                iArr[i3] = i2;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f6841d, 0);
            this.f6842e = 0;
            this.f6843f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f6841d[this.f6842e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f6843f == this.f6842e;
        }

        public int length() {
            return this.f6843f - this.f6842e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f6841d;
                int i2 = this.f6842e;
                int i3 = iArr[i2];
                this.f6842e = i2 + 1;
                iArr[i2] = 0;
                return i3;
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public String toString() {
            if (empty()) {
                return "";
            }
            StringBuilder sb = new StringBuilder("[");
            for (int i2 = this.f6842e; i2 < this.f6843f; i2++) {
                sb.append(String.valueOf(this.f6841d[i2]) + ",");
            }
            int length = sb.length();
            StringBuilder delete = sb.delete(length - 1, length);
            delete.append("]");
            return delete.toString();
        }
    }

    public static TbsCoreLoadStat getInstance() {
        if (f6834d == null) {
            f6834d = new TbsCoreLoadStat();
        }
        return f6834d;
    }

    public void a() {
        TbsSequenceQueue tbsSequenceQueue = this.f6835a;
        if (tbsSequenceQueue != null) {
            tbsSequenceQueue.clear();
        }
        this.f6836b = false;
    }

    public void a(Context context, int i2) {
        a(context, i2, null);
        TbsLog.e(TbsListener.tag_load_error, "" + i2);
    }

    public synchronized void a(Context context, int i2, Throwable th) {
        if (mLoadErrorCode == -1) {
            mLoadErrorCode = i2;
            TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "code=%d,desc=%s", Integer.valueOf(i2), String.valueOf(th));
            if (th != null) {
                TbsLogReport.getInstance(context).setLoadErrorCode(i2, th);
            } else {
                TbsLog.e("TbsCoreLoadStat", "setLoadErrorCode :: error is null with errorCode: " + i2 + "; Check & correct it!");
            }
            return;
        }
        TbsLog.w("TbsCoreLoadStat", "setLoadErrorCode :: error(" + mLoadErrorCode + ") was already reported; " + i2 + " is duplicated. Try to remove it!");
    }
}

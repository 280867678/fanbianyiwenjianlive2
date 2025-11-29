package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class TbsCoreLoadStat {

    /* renamed from: d */
    public static TbsCoreLoadStat f1431d = null;
    public static volatile int mLoadErrorCode = -1;

    /* renamed from: a */
    public TbsSequenceQueue f1432a = null;

    /* renamed from: b */
    public boolean f1433b = false;

    /* renamed from: c */
    public final int f1434c = 3;

    /* loaded from: classes4.dex */
    public class TbsSequenceQueue {

        /* renamed from: b */
        public int f1436b;

        /* renamed from: c */
        public int f1437c;

        /* renamed from: d */
        public int[] f1438d;

        /* renamed from: e */
        public int f1439e;

        /* renamed from: f */
        public int f1440f;

        public TbsSequenceQueue() {
            this.f1436b = 10;
            this.f1439e = 0;
            this.f1440f = 0;
            this.f1437c = 10;
            this.f1438d = new int[10];
        }

        public TbsSequenceQueue(int i, int i2) {
            this.f1436b = 10;
            this.f1439e = 0;
            this.f1440f = 0;
            this.f1437c = i2;
            int[] iArr = new int[i2];
            this.f1438d = iArr;
            iArr[0] = i;
            this.f1440f = 0 + 1;
        }

        public void add(int i) {
            int i2 = this.f1440f;
            if (i2 <= this.f1437c - 1) {
                int[] iArr = this.f1438d;
                this.f1440f = i2 + 1;
                iArr[i2] = i;
                return;
            }
            throw new IndexOutOfBoundsException("sequeue is full");
        }

        public void clear() {
            Arrays.fill(this.f1438d, 0);
            this.f1439e = 0;
            this.f1440f = 0;
        }

        public int element() {
            if (!empty()) {
                return this.f1438d[this.f1439e];
            }
            throw new IndexOutOfBoundsException("sequeue is null");
        }

        public boolean empty() {
            return this.f1440f == this.f1439e;
        }

        public int length() {
            return this.f1440f - this.f1439e;
        }

        public int remove() {
            if (!empty()) {
                int[] iArr = this.f1438d;
                int i = this.f1439e;
                int i2 = iArr[i];
                this.f1439e = i + 1;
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
            for (int i = this.f1439e; i < this.f1440f; i++) {
                sb.append(String.valueOf(this.f1438d[i]) + ",");
            }
            int length = sb.length();
            StringBuilder delete = sb.delete(length - 1, length);
            delete.append("]");
            return delete.toString();
        }
    }

    public static TbsCoreLoadStat getInstance() {
        if (f1431d == null) {
            f1431d = new TbsCoreLoadStat();
        }
        return f1431d;
    }

    /* renamed from: a */
    public void m874a(Context context, int i) {
        m873a(context, i, null);
        TbsLog.m218e(TbsListener.tag_load_error, "" + i);
    }

    /* renamed from: a */
    public synchronized void m873a(Context context, int i, Throwable th) {
        TbsLog.m218e("TbsCoreLoadStat", "[loadError] errorCode: " + i + ", details:" + String.valueOf(th));
        if (th != null) {
            if (mLoadErrorCode == -1) {
                mLoadErrorCode = i;
                TbsLogReport.getInstance(context).setLoadErrorCode(i, th);
                TbsLog.m215i("TbsCoreLoadStat", mLoadErrorCode + " report success!");
            } else {
                TbsLog.m208w("TbsCoreLoadStat", mLoadErrorCode + " is reported, others will be saved in local TbsLog!");
            }
        }
    }
}

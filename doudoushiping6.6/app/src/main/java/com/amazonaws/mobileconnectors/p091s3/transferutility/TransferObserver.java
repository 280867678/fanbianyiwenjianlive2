package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.database.Cursor;
import java.io.File;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver */
/* loaded from: classes2.dex */
public class TransferObserver {

    /* renamed from: a */
    private final int f7553a;

    /* renamed from: b */
    private final TransferDBUtil f7554b;

    /* renamed from: c */
    private String f7555c;

    /* renamed from: d */
    private String f7556d;

    /* renamed from: e */
    private long f7557e;

    /* renamed from: f */
    private long f7558f;

    /* renamed from: g */
    private TransferState f7559g;

    /* renamed from: h */
    private String f7560h;

    /* renamed from: i */
    private TransferListener f7561i;

    /* renamed from: j */
    private TransferStatusListener f7562j;

    TransferObserver(int i, TransferDBUtil transferDBUtil, String str, String str2, File file) {
        this.f7553a = i;
        this.f7554b = transferDBUtil;
        this.f7555c = str;
        this.f7556d = str2;
        this.f7560h = file.getAbsolutePath();
        this.f7557e = file.length();
        this.f7559g = TransferState.WAITING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TransferObserver(int i, TransferDBUtil transferDBUtil, String str, String str2, File file, TransferListener transferListener) {
        this(i, transferDBUtil, str, str2, file);
        m64710a(transferListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TransferObserver(int i, TransferDBUtil transferDBUtil) {
        this.f7553a = i;
        this.f7554b = transferDBUtil;
    }

    /* renamed from: a */
    public void m64712a() {
        Cursor cursor = null;
        try {
            cursor = this.f7554b.m64756a(this.f7553a);
            if (cursor.moveToFirst()) {
                m64711a(cursor);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m64711a(Cursor cursor) {
        this.f7555c = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7662f));
        this.f7556d = cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7663g));
        this.f7557e = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7664h));
        this.f7558f = cursor.getLong(cursor.getColumnIndexOrThrow(TransferTable.f7665i));
        this.f7559g = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow(TransferTable.f7661e)));
        this.f7560h = cursor.getString(cursor.getColumnIndexOrThrow("file"));
    }

    /* renamed from: a */
    public void m64710a(TransferListener transferListener) {
        if (transferListener != null) {
            synchronized (this) {
                m64699i();
                this.f7562j = new TransferStatusListener();
                TransferStatusUpdater.m64681a(this.f7553a, this.f7562j);
                this.f7561i = transferListener;
                TransferStatusUpdater.m64681a(this.f7553a, this.f7561i);
            }
        }
    }

    /* renamed from: b */
    public int m64707b() {
        return this.f7553a;
    }

    /* renamed from: c */
    public String m64705c() {
        return this.f7555c;
    }

    /* renamed from: d */
    public String m64704d() {
        return this.f7556d;
    }

    /* renamed from: e */
    public long m64703e() {
        return this.f7557e;
    }

    /* renamed from: f */
    public String m64702f() {
        return this.f7560h;
    }

    /* renamed from: g */
    public long m64701g() {
        return this.f7558f;
    }

    /* renamed from: h */
    public TransferState m64700h() {
        return this.f7559g;
    }

    /* renamed from: i */
    public void m64699i() {
        synchronized (this) {
            if (this.f7561i != null) {
                TransferStatusUpdater.m64674b(this.f7553a, this.f7561i);
                this.f7561i = null;
            }
            if (this.f7562j != null) {
                TransferStatusUpdater.m64674b(this.f7553a, this.f7562j);
                this.f7562j = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver$TransferStatusListener */
    /* loaded from: classes2.dex */
    public class TransferStatusListener implements TransferListener {
        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferListener
        /* renamed from: a */
        public void mo64696a(int i, Exception exc) {
        }

        private TransferStatusListener() {
        }

        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferListener
        /* renamed from: a */
        public void mo64697a(int i, TransferState transferState) {
            TransferObserver.this.f7559g = transferState;
        }

        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferListener
        /* renamed from: a */
        public void mo64698a(int i, long j, long j2) {
            TransferObserver.this.f7558f = j;
            TransferObserver.this.f7557e = j2;
        }
    }

    public String toString() {
        return "TransferObserver{id=" + this.f7553a + ", bucket='" + this.f7555c + "', key='" + this.f7556d + "', bytesTotal=" + this.f7557e + ", bytesTransferred=" + this.f7558f + ", transferState=" + this.f7559g + ", filePath='" + this.f7560h + "'}";
    }
}

package p067e.p068a.p084r.p085a.p086a;

import android.database.Cursor;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferStatusUpdater;
import java.io.File;

/* renamed from: e.a.r.a.a.g */
/* loaded from: classes.dex */
public class TransferObserver {

    /* renamed from: a */
    public final int f11895a;

    /* renamed from: b */
    public String f11896b;

    /* renamed from: c */
    public String f11897c;

    /* renamed from: d */
    public long f11898d;

    /* renamed from: e */
    public long f11899e;

    /* renamed from: f */
    public TransferState f11900f;

    /* renamed from: g */
    public String f11901g;

    /* renamed from: h */
    public TransferListener f11902h;

    /* renamed from: i */
    public C3926b f11903i;

    /* compiled from: TransferObserver.java */
    /* renamed from: e.a.r.a.a.g$b */
    /* loaded from: classes.dex */
    public class C3926b implements TransferListener {
        public C3926b() {
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10723a(int i, TransferState transferState) {
            TransferObserver.this.f11900f = transferState;
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10722a(int i, Exception exc) {
        }

        @Override // p067e.p068a.p084r.p085a.p086a.TransferListener
        /* renamed from: a */
        public void mo10724a(int i, long j, long j2) {
            TransferObserver.this.f11899e = j;
            TransferObserver.this.f11898d = j2;
        }
    }

    public TransferObserver(int i, TransferDBUtil dVar, String str, String str2, File file) {
        this.f11895a = i;
        this.f11896b = str;
        this.f11897c = str2;
        this.f11901g = file.getAbsolutePath();
        this.f11898d = file.length();
        this.f11900f = TransferState.WAITING;
    }

    public String toString() {
        return "TransferObserver{id=" + this.f11895a + ", bucket='" + this.f11896b + "', key='" + this.f11897c + "', bytesTotal=" + this.f11898d + ", bytesTransferred=" + this.f11899e + ", transferState=" + this.f11900f + ", filePath='" + this.f11901g + "'}";
    }

    /* renamed from: b */
    public int m10726b() {
        return this.f11895a;
    }

    /* renamed from: a */
    public void m10730a(Cursor cursor) {
        this.f11896b = cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"));
        this.f11897c = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        this.f11898d = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
        this.f11899e = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_current"));
        this.f11900f = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state")));
        this.f11901g = cursor.getString(cursor.getColumnIndexOrThrow("file"));
    }

    public TransferObserver(int i, TransferDBUtil dVar, String str, String str2, File file, TransferListener fVar) {
        this(i, dVar, str, str2, file);
        m10729a(fVar);
    }

    public TransferObserver(int i, TransferDBUtil dVar) {
        this.f11895a = i;
    }

    /* renamed from: a */
    public void m10729a(TransferListener fVar) {
        if (fVar != null) {
            synchronized (this) {
                m10731a();
                this.f11903i = new C3926b();
                TransferStatusUpdater.m21419a(this.f11895a, this.f11903i);
                this.f11902h = fVar;
                TransferStatusUpdater.m21419a(this.f11895a, this.f11902h);
            }
        }
    }

    /* renamed from: a */
    public void m10731a() {
        synchronized (this) {
            if (this.f11902h != null) {
                TransferStatusUpdater.m21413b(this.f11895a, this.f11902h);
                this.f11902h = null;
            }
            if (this.f11903i != null) {
                TransferStatusUpdater.m21413b(this.f11895a, this.f11903i);
                this.f11903i = null;
            }
        }
    }
}

package e.a.r.a.a;

import android.database.Cursor;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater;
import java.io.File;

/* compiled from: TransferObserver.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public final int f7675a;

    /* renamed from: b  reason: collision with root package name */
    public String f7676b;

    /* renamed from: c  reason: collision with root package name */
    public String f7677c;

    /* renamed from: d  reason: collision with root package name */
    public long f7678d;

    /* renamed from: e  reason: collision with root package name */
    public long f7679e;

    /* renamed from: f  reason: collision with root package name */
    public TransferState f7680f;

    /* renamed from: g  reason: collision with root package name */
    public String f7681g;

    /* renamed from: h  reason: collision with root package name */
    public f f7682h;

    /* renamed from: i  reason: collision with root package name */
    public b f7683i;

    /* compiled from: TransferObserver.java */
    /* loaded from: classes.dex */
    public class b implements f {
        public b() {
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, TransferState transferState) {
            g.this.f7680f = transferState;
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, Exception exc) {
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, long j, long j2) {
            g.this.f7679e = j;
            g.this.f7678d = j2;
        }
    }

    public g(int i2, d dVar, String str, String str2, File file) {
        this.f7675a = i2;
        this.f7676b = str;
        this.f7677c = str2;
        this.f7681g = file.getAbsolutePath();
        this.f7678d = file.length();
        this.f7680f = TransferState.WAITING;
    }

    public String toString() {
        return "TransferObserver{id=" + this.f7675a + ", bucket='" + this.f7676b + "', key='" + this.f7677c + "', bytesTotal=" + this.f7678d + ", bytesTransferred=" + this.f7679e + ", transferState=" + this.f7680f + ", filePath='" + this.f7681g + "'}";
    }

    public int b() {
        return this.f7675a;
    }

    public void a(Cursor cursor) {
        this.f7676b = cursor.getString(cursor.getColumnIndexOrThrow("bucket_name"));
        this.f7677c = cursor.getString(cursor.getColumnIndexOrThrow("key"));
        this.f7678d = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_total"));
        this.f7679e = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_current"));
        this.f7680f = TransferState.getState(cursor.getString(cursor.getColumnIndexOrThrow("state")));
        this.f7681g = cursor.getString(cursor.getColumnIndexOrThrow("file"));
    }

    public g(int i2, d dVar, String str, String str2, File file, f fVar) {
        this(i2, dVar, str, str2, file);
        a(fVar);
    }

    public g(int i2, d dVar) {
        this.f7675a = i2;
    }

    public void a(f fVar) {
        if (fVar != null) {
            synchronized (this) {
                a();
                this.f7683i = new b();
                TransferStatusUpdater.a(this.f7675a, this.f7683i);
                this.f7682h = fVar;
                TransferStatusUpdater.a(this.f7675a, this.f7682h);
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (this.f7682h != null) {
                TransferStatusUpdater.b(this.f7675a, this.f7682h);
                this.f7682h = null;
            }
            if (this.f7683i != null) {
                TransferStatusUpdater.b(this.f7675a, this.f7683i);
                this.f7683i = null;
            }
        }
    }
}

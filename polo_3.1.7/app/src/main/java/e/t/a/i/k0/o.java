package e.t.a.i.k0;

import android.content.Context;
import android.text.TextUtils;
import com.amazonaws.Protocol;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.a.d;
import e.a.j.i;
import e.a.r.a.a.f;
import e.a.r.a.a.g;
import e.a.r.a.a.k;
import e.a.u.a.b;
import e.b.a.b.m;
import e.b.a.b.s;
import f.a.r;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: UploadAmazonUtils.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public Context f14005a;

    /* renamed from: b  reason: collision with root package name */
    public k f14006b;

    /* renamed from: c  reason: collision with root package name */
    public Map<Integer, HJProductContentEntity> f14007c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public Map<Integer, g> f14008d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public c f14009e;

    /* compiled from: UploadAmazonUtils.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<HJProductKeyEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f14010b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ HJProductContentEntity f14011c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ f f14012d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, boolean z, File file, HJProductContentEntity hJProductContentEntity, f fVar) {
            super(context, z);
            this.f14010b = file;
            this.f14011c = hJProductContentEntity;
            this.f14012d = fVar;
        }

        /* renamed from: a */
        public void accept(HJProductKeyEntity hJProductKeyEntity) {
            o.this.a(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
            m.a().b(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
            m.a().b(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
            o.this.c(this.f14010b, this.f14011c, this.f14012d);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            if (o.this.f14009e != null) {
                o.this.f14009e.a(this.f14011c);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: UploadAmazonUtils.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HJProductKeyEntity> {
        public b(o oVar) {
        }
    }

    /* compiled from: UploadAmazonUtils.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(HJProductContentEntity hJProductContentEntity);
    }

    public o(Context context) {
        this.f14005a = context;
    }

    public void b(File file, HJProductContentEntity hJProductContentEntity, f fVar) {
        ApiRetrofit.getInstance().getApiService().productKeyService(new RequestParams().getDefaultParams()).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(this.f14005a, false, file, hJProductContentEntity, fVar));
    }

    public final void c(File file, HJProductContentEntity hJProductContentEntity, f fVar) {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(a(file.getName()));
        g b2 = this.f14006b.b(hJProductContentEntity.bucket, hJProductContentEntity.objectKey, file, objectMetadata, CannedAccessControlList.PublicRead);
        hJProductContentEntity.s3TaskId = b2.b();
        this.f14007c.put(Integer.valueOf(b2.b()), hJProductContentEntity);
        this.f14008d.put(Integer.valueOf(b2.b()), b2);
        b2.a(fVar);
    }

    public void a(File file, HJProductContentEntity hJProductContentEntity, f fVar) {
        if (file == null || !file.exists()) {
            hJProductContentEntity.uploadStatus = 8;
            s.a(this.f14005a.getString(R$string.fq_hj_no_file));
            return;
        }
        String c2 = m.a().c(ConstantUtils.S3_KEY_EXPIRE);
        if (System.currentTimeMillis() - Long.valueOf(m.a().b(ConstantUtils.S3_KEY_START_TIME)).longValue() > NumberUtils.string2long(c2)) {
            b(file, hJProductContentEntity, fVar);
        } else {
            c(file, hJProductContentEntity, fVar);
        }
    }

    public HJProductContentEntity b(int i2) {
        return this.f14007c.get(Integer.valueOf(i2));
    }

    public void c(int i2) {
        if (i2 != -1) {
            this.f14006b.d(i2);
        }
    }

    public void a(c cVar) {
        this.f14009e = cVar;
    }

    public void a(String str, String str2, String str3) {
        i iVar = new i(str, str2);
        e.a.s.a c2 = e.a.s.a.c("us-east-1");
        d dVar = new d();
        dVar.c(3);
        dVar.a(TransferUtilityOptions.MILLIS_IN_MINUTE);
        dVar.d(TransferUtilityOptions.MILLIS_IN_MINUTE);
        dVar.a(Protocol.HTTP);
        dVar.b(50);
        AmazonS3Client amazonS3Client = new AmazonS3Client(iVar, c2, dVar);
        b.C0070b e2 = e.a.u.a.b.e();
        e2.a(true);
        e.a.u.a.b a2 = e2.a();
        amazonS3Client.a(str3);
        amazonS3Client.a(a2);
        k.b a3 = k.a();
        a3.a(this.f14005a.getApplicationContext());
        a3.a(amazonS3Client);
        this.f14006b = a3.a();
    }

    public String a(String str) {
        return (!TextUtils.isEmpty(str) && !str.endsWith(".jpg")) ? str.endsWith(".png") ? "image/png" : str.endsWith(PictureFileUtils.POST_VIDEO) ? "video/mp4" : str.endsWith(".3gp") ? "video/3gp" : str.endsWith(".mpg") ? "video/mpeg" : str.endsWith(".avi") ? "video/avi" : str.endsWith(".mov") ? "video/mov" : str.endsWith(".mkv") ? "video/x-matroska" : "image/jpeg" : "image/jpeg";
    }

    public void a(int i2, f fVar) {
        if (i2 != -1) {
            this.f14006b.e(i2);
            this.f14008d.get(Integer.valueOf(i2)).a(fVar);
        }
    }

    public void a(int i2) {
        if (i2 != -1) {
            this.f14006b.b(i2);
            this.f14008d.remove(Integer.valueOf(i2));
            this.f14007c.remove(Integer.valueOf(i2));
        }
    }

    public void a() {
        for (g gVar : this.f14008d.values()) {
            this.f14006b.b(gVar.b());
        }
        this.f14008d.clear();
        this.f14007c.clear();
    }
}

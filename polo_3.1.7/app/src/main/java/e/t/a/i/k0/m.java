package e.t.a.i.k0;

import com.slzhibo.library.model.HJProductContentEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ProductEntityManage.java */
/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public List<HJProductContentEntity> f13990a;

    /* renamed from: b  reason: collision with root package name */
    public List<HJProductContentEntity> f13991b;

    /* renamed from: c  reason: collision with root package name */
    public List<String> f13992c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f13993d;

    /* renamed from: e  reason: collision with root package name */
    public List<HJProductContentEntity> f13994e;

    /* compiled from: ProductEntityManage.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final m f13995a = new m();
    }

    public static m g() {
        return b.f13995a;
    }

    public void a(String str) {
        if (!this.f13993d.contains(str)) {
            this.f13993d.add(str);
        }
    }

    public void b(List<HJProductContentEntity> list) {
        this.f13990a.clear();
        this.f13990a.addAll(list);
    }

    public List<HJProductContentEntity> c() {
        return this.f13990a;
    }

    public void d(List<HJProductContentEntity> list) {
        this.f13991b.clear();
        this.f13991b.addAll(list);
    }

    public List<String> e() {
        return this.f13992c;
    }

    public List<HJProductContentEntity> f() {
        return this.f13991b;
    }

    public m() {
        this.f13990a = new ArrayList();
        this.f13991b = new ArrayList();
        this.f13992c = new ArrayList();
        this.f13993d = new ArrayList();
        this.f13994e = new ArrayList();
    }

    public void c(List<HJProductContentEntity> list) {
        if (list != null) {
            this.f13992c.clear();
            for (HJProductContentEntity hJProductContentEntity : list) {
                if (hJProductContentEntity.isUploadCompleteBoolean()) {
                    this.f13992c.add(hJProductContentEntity.uploadId);
                }
            }
        }
    }

    public void a(List<HJProductContentEntity> list) {
        if (list != null) {
            for (HJProductContentEntity hJProductContentEntity : list) {
                if (hJProductContentEntity.isUploadCompleteBoolean()) {
                    this.f13994e.add(hJProductContentEntity);
                }
            }
        }
    }

    public List<String> b() {
        return this.f13993d;
    }

    public List<HJProductContentEntity> d() {
        return this.f13994e;
    }

    public void a() {
        List<HJProductContentEntity> list = this.f13990a;
        if (list != null) {
            list.clear();
        }
        List<HJProductContentEntity> list2 = this.f13991b;
        if (list2 != null) {
            list2.clear();
        }
    }
}

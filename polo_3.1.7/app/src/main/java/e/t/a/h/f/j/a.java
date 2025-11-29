package e.t.a.h.f.j;

import com.slzhibo.library.model.TaskBoxEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TaskBoxUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public List<TaskBoxEntity> f13134a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f13135b = false;

    /* compiled from: TaskBoxUtils.java */
    /* renamed from: e.t.a.h.f.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0135a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f13136a = new a();
    }

    public static a e() {
        return C0135a.f13136a;
    }

    public void a(String str) {
    }

    public void a(boolean z) {
        this.f13135b = z;
    }

    public void b() {
        this.f13134a.clear();
    }

    public List<TaskBoxEntity> c() {
        return this.f13134a;
    }

    public boolean d() {
        return this.f13135b;
    }

    public void a(List<TaskBoxEntity> list) {
        this.f13134a = list;
    }

    public void a() {
        b();
        a("0");
    }
}

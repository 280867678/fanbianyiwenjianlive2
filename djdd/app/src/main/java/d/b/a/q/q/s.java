package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import d.b.a.q.k;
import d.b.a.q.q.n;
import java.io.InputStream;

/* compiled from: ResourceLoader.java */
/* loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f6894c = "ResourceLoader";

    /* renamed from: a  reason: collision with root package name */
    private final n<Uri, Data> f6895a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f6896b;

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f6897a;

        public a(Resources resources) {
            this.f6897a = resources;
        }

        @Override // d.b.a.q.q.o
        public n<Integer, AssetFileDescriptor> a(r rVar) {
            return new s(this.f6897a, rVar.a(Uri.class, AssetFileDescriptor.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f6898a;

        public b(Resources resources) {
            this.f6898a = resources;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Integer, ParcelFileDescriptor> a(r rVar) {
            return new s(this.f6898a, rVar.a(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class c implements o<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f6899a;

        public c(Resources resources) {
            this.f6899a = resources;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Integer, InputStream> a(r rVar) {
            return new s(this.f6899a, rVar.a(Uri.class, InputStream.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f6900a;

        public d(Resources resources) {
            this.f6900a = resources;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Integer, Uri> a(r rVar) {
            return new s(this.f6900a, v.a());
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f6896b = resources;
        this.f6895a = nVar;
    }

    @h0
    private Uri b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f6896b.getResourcePackageName(num.intValue()) + '/' + this.f6896b.getResourceTypeName(num.intValue()) + '/' + this.f6896b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e2) {
            if (!Log.isLoggable(f6894c, 5)) {
                return null;
            }
            Log.w(f6894c, "Received invalid resource id: " + num, e2);
            return null;
        }
    }

    public boolean a(@g0 Integer num) {
        return true;
    }

    public n.a<Data> a(@g0 Integer num, int i2, int i3, @g0 k kVar) {
        Uri b2 = b(num);
        if (b2 == null) {
            return null;
        }
        return this.f6895a.a(b2, i2, i3, kVar);
    }
}

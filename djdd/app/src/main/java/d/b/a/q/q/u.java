package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import d.b.a.q.k;
import d.b.a.q.q.n;
import java.io.File;
import java.io.InputStream;

/* compiled from: StringLoader.java */
/* loaded from: classes.dex */
public class u<Data> implements n<String, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final n<Uri, Data> f6903a;

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // d.b.a.q.q.o
        public n<String, AssetFileDescriptor> a(r rVar) {
            return new u(rVar.a(Uri.class, AssetFileDescriptor.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // d.b.a.q.q.o
        @g0
        public n<String, ParcelFileDescriptor> a(r rVar) {
            return new u(rVar.a(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: StringLoader.java */
    /* loaded from: classes.dex */
    public static class c implements o<String, InputStream> {
        @Override // d.b.a.q.q.o
        @g0
        public n<String, InputStream> a(r rVar) {
            return new u(rVar.a(Uri.class, InputStream.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public u(n<Uri, Data> nVar) {
        this.f6903a = nVar;
    }

    @h0
    private static Uri b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return c(str);
        }
        Uri parse = Uri.parse(str);
        return parse.getScheme() == null ? c(str) : parse;
    }

    private static Uri c(String str) {
        return Uri.fromFile(new File(str));
    }

    public boolean a(@g0 String str) {
        return true;
    }

    public n.a<Data> a(@g0 String str, int i2, int i3, @g0 k kVar) {
        Uri b2 = b(str);
        if (b2 == null) {
            return null;
        }
        return this.f6903a.a(b2, i2, i3, kVar);
    }
}

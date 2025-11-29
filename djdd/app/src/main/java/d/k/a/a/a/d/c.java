package d.k.a.a.a.d;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: DownloadAlertDialogInfo.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public Context f9624a;

    /* renamed from: b  reason: collision with root package name */
    public String f9625b;

    /* renamed from: c  reason: collision with root package name */
    public String f9626c;

    /* renamed from: d  reason: collision with root package name */
    public String f9627d;

    /* renamed from: e  reason: collision with root package name */
    public String f9628e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f9629f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable f9630g;

    /* renamed from: h  reason: collision with root package name */
    public AbstractC0284c f9631h;

    /* renamed from: i  reason: collision with root package name */
    public View f9632i;

    /* renamed from: j  reason: collision with root package name */
    public int f9633j;

    /* compiled from: DownloadAlertDialogInfo.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Context f9634a;

        /* renamed from: b  reason: collision with root package name */
        private String f9635b;

        /* renamed from: c  reason: collision with root package name */
        private String f9636c;

        /* renamed from: d  reason: collision with root package name */
        private String f9637d;

        /* renamed from: e  reason: collision with root package name */
        private String f9638e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f9639f;

        /* renamed from: g  reason: collision with root package name */
        private Drawable f9640g;

        /* renamed from: h  reason: collision with root package name */
        private AbstractC0284c f9641h;

        /* renamed from: i  reason: collision with root package name */
        public View f9642i;

        /* renamed from: j  reason: collision with root package name */
        public int f9643j;

        public b(Context context) {
            this.f9634a = context;
        }

        public b a(String str) {
            this.f9635b = str;
            return this;
        }

        public b b(String str) {
            this.f9636c = str;
            return this;
        }

        public b c(String str) {
            this.f9637d = str;
            return this;
        }

        public b d(String str) {
            this.f9638e = str;
            return this;
        }

        public b a(boolean z) {
            this.f9639f = z;
            return this;
        }

        public b a(Drawable drawable) {
            this.f9640g = drawable;
            return this;
        }

        public b a(AbstractC0284c cVar) {
            this.f9641h = cVar;
            return this;
        }

        public b a(int i2) {
            this.f9643j = i2;
            return this;
        }

        public c a() {
            return new c(this);
        }
    }

    /* compiled from: DownloadAlertDialogInfo.java */
    /* renamed from: d.k.a.a.a.d.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0284c {
        void a(DialogInterface dialogInterface);

        void b(DialogInterface dialogInterface);

        void c(DialogInterface dialogInterface);
    }

    private c(b bVar) {
        this.f9629f = true;
        this.f9624a = bVar.f9634a;
        this.f9625b = bVar.f9635b;
        this.f9626c = bVar.f9636c;
        this.f9627d = bVar.f9637d;
        this.f9628e = bVar.f9638e;
        this.f9629f = bVar.f9639f;
        this.f9630g = bVar.f9640g;
        this.f9631h = bVar.f9641h;
        this.f9632i = bVar.f9642i;
        this.f9633j = bVar.f9643j;
    }
}

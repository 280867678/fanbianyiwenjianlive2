package jp.wasabeef.p490a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import jp.wasabeef.p490a.p491a.C19078a;
import jp.wasabeef.p490a.p491a.C19079b;
import jp.wasabeef.p490a.p491a.C19080c;
import jp.wasabeef.p490a.p491a.C19084d;

/* renamed from: jp.wasabeef.a.a */
/* loaded from: classes.dex */
public class C19070a {

    /* renamed from: a */
    private static final String f59594a = "a";

    /* renamed from: a */
    public static C19073b m14647a(Context context) {
        return new C19073b(context);
    }

    /* renamed from: a */
    public static void m14646a(ViewGroup viewGroup) {
        View findViewWithTag = viewGroup.findViewWithTag(f59594a);
        if (findViewWithTag != null) {
            viewGroup.removeView(findViewWithTag);
        }
    }

    /* renamed from: jp.wasabeef.a.a$b */
    /* loaded from: classes.dex */
    public static class C19073b {

        /* renamed from: a */
        private View f59602a;

        /* renamed from: b */
        private Context f59603b;

        /* renamed from: d */
        private boolean f59605d;

        /* renamed from: e */
        private boolean f59606e;

        /* renamed from: g */
        private C19075c.AbstractC19077a f59608g;

        /* renamed from: f */
        private int f59607f = 300;

        /* renamed from: c */
        private C19079b f59604c = new C19079b();

        public C19073b(Context context) {
            this.f59603b = context;
            this.f59602a = new View(context);
            this.f59602a.setTag(C19070a.f59594a);
        }

        /* renamed from: a */
        public C19073b m14638a(int i) {
            this.f59604c.f59622e = i;
            return this;
        }

        /* renamed from: b */
        public C19073b m14629b(int i) {
            this.f59604c.f59623f = i;
            return this;
        }

        /* renamed from: c */
        public C19073b m14628c(int i) {
            this.f59604c.f59624g = i;
            return this;
        }

        /* renamed from: a */
        public C19073b m14639a() {
            this.f59605d = true;
            return this;
        }

        /* renamed from: a */
        public C19073b m14631a(C19075c.AbstractC19077a aVar) {
            this.f59605d = true;
            this.f59608g = aVar;
            return this;
        }

        /* renamed from: b */
        public C19073b m14630b() {
            this.f59606e = true;
            return this;
        }

        /* renamed from: d */
        public C19073b m14627d(int i) {
            this.f59606e = true;
            this.f59607f = i;
            return this;
        }

        /* renamed from: a */
        public C19075c m14636a(View view) {
            return new C19075c(this.f59603b, view, this.f59604c, this.f59605d, this.f59608g);
        }

        /* renamed from: a */
        public C19071a m14637a(Bitmap bitmap) {
            return new C19071a(this.f59603b, bitmap, this.f59604c, this.f59605d, this.f59608g);
        }

        /* renamed from: a */
        public void m14635a(final ViewGroup viewGroup) {
            this.f59604c.f59620c = viewGroup.getMeasuredWidth();
            this.f59604c.f59621d = viewGroup.getMeasuredHeight();
            if (this.f59605d) {
                new C19080c(viewGroup, this.f59604c, new C19080c.AbstractC19083a() { // from class: jp.wasabeef.a.a.b.1
                    @Override // jp.wasabeef.p490a.p491a.C19080c.AbstractC19083a
                    /* renamed from: a */
                    public void mo14618a(BitmapDrawable bitmapDrawable) {
                        C19073b.this.m14634a(viewGroup, bitmapDrawable);
                        if (C19073b.this.f59608g != null) {
                            C19073b.this.f59608g.m14617a(bitmapDrawable);
                        }
                    }
                }).m14626a();
            } else {
                m14634a(viewGroup, new BitmapDrawable(this.f59603b.getResources(), C19078a.m14642a(viewGroup, this.f59604c)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14634a(ViewGroup viewGroup, Drawable drawable) {
            C19084d.m14615a(this.f59602a, drawable);
            viewGroup.addView(this.f59602a);
            if (this.f59606e) {
                C19084d.m14616a(this.f59602a, this.f59607f);
            }
        }
    }

    /* renamed from: jp.wasabeef.a.a$a */
    /* loaded from: classes.dex */
    public static class C19071a {

        /* renamed from: a */
        private Context f59595a;

        /* renamed from: b */
        private Bitmap f59596b;

        /* renamed from: c */
        private C19079b f59597c;

        /* renamed from: d */
        private boolean f59598d;

        /* renamed from: e */
        private C19075c.AbstractC19077a f59599e;

        public C19071a(Context context, Bitmap bitmap, C19079b bVar, boolean z, C19075c.AbstractC19077a aVar) {
            this.f59595a = context;
            this.f59596b = bitmap;
            this.f59597c = bVar;
            this.f59598d = z;
            this.f59599e = aVar;
        }

        /* renamed from: a */
        public void m14641a(final ImageView imageView) {
            this.f59597c.f59620c = this.f59596b.getWidth();
            this.f59597c.f59621d = this.f59596b.getHeight();
            if (this.f59598d) {
                new C19080c(imageView.getContext(), this.f59596b, this.f59597c, new C19080c.AbstractC19083a() { // from class: jp.wasabeef.a.a.a.1
                    @Override // jp.wasabeef.p490a.p491a.C19080c.AbstractC19083a
                    /* renamed from: a */
                    public void mo14618a(BitmapDrawable bitmapDrawable) {
                        if (C19071a.this.f59599e == null) {
                            imageView.setImageDrawable(bitmapDrawable);
                        } else {
                            C19071a.this.f59599e.m14617a(bitmapDrawable);
                        }
                    }
                }).m14626a();
            } else {
                imageView.setImageDrawable(new BitmapDrawable(this.f59595a.getResources(), C19078a.m14644a(imageView.getContext(), this.f59596b, this.f59597c)));
            }
        }
    }

    /* renamed from: jp.wasabeef.a.a$c */
    /* loaded from: classes.dex */
    public static class C19075c {

        /* renamed from: a */
        private Context f59611a;

        /* renamed from: b */
        private View f59612b;

        /* renamed from: c */
        private C19079b f59613c;

        /* renamed from: d */
        private boolean f59614d;

        /* renamed from: e */
        private AbstractC19077a f59615e;

        /* renamed from: jp.wasabeef.a.a$c$a */
        /* loaded from: classes.dex */
        public interface AbstractC19077a {
            /* renamed from: a */
            void m14617a(BitmapDrawable bitmapDrawable);
        }

        public C19075c(Context context, View view, C19079b bVar, boolean z, AbstractC19077a aVar) {
            this.f59611a = context;
            this.f59612b = view;
            this.f59613c = bVar;
            this.f59614d = z;
            this.f59615e = aVar;
        }

        /* renamed from: a */
        public void m14625a(final ImageView imageView) {
            this.f59613c.f59620c = this.f59612b.getMeasuredWidth();
            this.f59613c.f59621d = this.f59612b.getMeasuredHeight();
            if (this.f59614d) {
                new C19080c(this.f59612b, this.f59613c, new C19080c.AbstractC19083a() { // from class: jp.wasabeef.a.a.c.1
                    @Override // jp.wasabeef.p490a.p491a.C19080c.AbstractC19083a
                    /* renamed from: a */
                    public void mo14618a(BitmapDrawable bitmapDrawable) {
                        if (C19075c.this.f59615e == null) {
                            imageView.setImageDrawable(bitmapDrawable);
                        } else {
                            C19075c.this.f59615e.m14617a(bitmapDrawable);
                        }
                    }
                }).m14626a();
            } else {
                imageView.setImageDrawable(new BitmapDrawable(this.f59611a.getResources(), C19078a.m14642a(this.f59612b, this.f59613c)));
            }
        }
    }
}

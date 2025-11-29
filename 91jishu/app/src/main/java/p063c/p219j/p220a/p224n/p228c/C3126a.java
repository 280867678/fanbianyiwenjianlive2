package p063c.p219j.p220a.p224n.p228c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0557j;
import com.huantansheng.easyphotos.models.sticker.view.BitmapSticker;
import com.huantansheng.easyphotos.models.sticker.view.EditFragment;
import com.huantansheng.easyphotos.models.sticker.view.TextSticker;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.p224n.p228c.p229b.C3128a;
import p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a;
import p063c.p219j.p220a.p233q.p236c.AbstractC3143b;
import p063c.p219j.p220a.p233q.p236c.C3135a;

/* renamed from: c.j.a.n.c.a */
/* loaded from: classes.dex */
public class C3126a {

    /* renamed from: a */
    public static final ArrayList<C3128a> f13104a = new ArrayList<>();

    /* renamed from: b */
    public List<BitmapSticker> f13105b = new ArrayList();

    /* renamed from: c */
    public List<TextSticker> f13106c = new ArrayList();

    /* renamed from: d */
    public BitmapSticker f13107d;

    /* renamed from: e */
    public TextSticker f13108e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.n.c.a$a */
    /* loaded from: classes.dex */
    public class C3127a implements AbstractC3130a {

        /* renamed from: a */
        final /* synthetic */ TextSticker f13109a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0557j f13110b;

        C3127a(TextSticker textSticker, AbstractC0557j abstractC0557j) {
            C3126a.this = r1;
            this.f13109a = textSticker;
            this.f13110b = abstractC0557j;
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a
        /* renamed from: a */
        public void mo15018a() {
            EditFragment.m8122P(this.f13110b, this.f13109a);
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a
        /* renamed from: b */
        public void mo15017b() {
            TextSticker textSticker = C3126a.this.f13108e;
            if (textSticker == null || textSticker == this.f13109a) {
                return;
            }
            textSticker.setUsing(false);
            C3126a.this.f13108e = this.f13109a;
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a
        /* renamed from: c */
        public void mo15016c() {
            C3126a.this.f13106c.remove(this.f13109a);
            C3126a.this.f13106c.add(this.f13109a);
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a
        public void onDelete() {
            C3126a.this.f13106c.remove(this.f13109a);
        }
    }

    /* renamed from: a */
    public void m15022a(Context context, AbstractC0557j abstractC0557j, String str, ViewGroup viewGroup) {
        if (this.f13106c.size() > 0) {
            List<TextSticker> list = this.f13106c;
            if (!list.get(list.size() - 1).f19997a) {
                List<TextSticker> list2 = this.f13106c;
                list2.get(list2.size() - 1).m8097o();
            }
        }
        TextSticker textSticker = new TextSticker(context, str, viewGroup.getWidth() / 2, viewGroup.getHeight() / 2);
        textSticker.setOnStickerClickListener(new C3127a(textSticker, abstractC0557j));
        BitmapSticker bitmapSticker = this.f13107d;
        if (bitmapSticker != null) {
            bitmapSticker.setUsing(false);
        }
        viewGroup.addView(textSticker);
        this.f13108e = textSticker;
        this.f13106c.add(textSticker);
    }

    /* renamed from: b */
    public void m15021b(Activity activity, ViewGroup viewGroup, View view, int i, int i2, String str, String str2, boolean z, AbstractC3143b abstractC3143b) {
        Bitmap bitmap;
        BitmapSticker bitmapSticker = this.f13107d;
        if (bitmapSticker != null && bitmapSticker.m8131c()) {
            this.f13107d.setUsing(false);
        }
        TextSticker textSticker = this.f13108e;
        if (textSticker != null && textSticker.m8087y()) {
            this.f13108e.setUsing(false);
        }
        for (BitmapSticker bitmapSticker2 : this.f13105b) {
            if (bitmapSticker2.m8131c()) {
                bitmapSticker2.setUsing(false);
            }
        }
        for (TextSticker textSticker2 : this.f13106c) {
            if (textSticker2.m8087y()) {
                textSticker2.setUsing(false);
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        viewGroup.draw(new Canvas(createBitmap));
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        C3135a.m14988e(createBitmap);
        if (view.getWidth() > i || view.getHeight() > i2) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap2, i, i2, true);
            C3135a.m14988e(createBitmap2);
            bitmap = createScaledBitmap;
        } else {
            bitmap = createBitmap2;
        }
        C3104b.m15046f(activity, str, str2, bitmap, z, abstractC3143b);
    }
}

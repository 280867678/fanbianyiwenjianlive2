package p063c.p221k.p222a.p226n.p230c;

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
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p226n.p230c.p231b.C3152a;
import p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a;
import p063c.p221k.p222a.p235q.p238c.AbstractC3167b;
import p063c.p221k.p222a.p235q.p238c.C3159a;

/* renamed from: c.k.a.n.c.a */
/* loaded from: classes.dex */
public class C3150a {

    /* renamed from: a */
    public static final ArrayList<C3152a> f13132a = new ArrayList<>();

    /* renamed from: b */
    public List<BitmapSticker> f13133b = new ArrayList();

    /* renamed from: c */
    public List<TextSticker> f13134c = new ArrayList();

    /* renamed from: d */
    public BitmapSticker f13135d;

    /* renamed from: e */
    public TextSticker f13136e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.n.c.a$a */
    /* loaded from: classes.dex */
    public class C3151a implements AbstractC3154a {

        /* renamed from: a */
        final /* synthetic */ TextSticker f13137a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0557j f13138b;

        C3151a(TextSticker textSticker, AbstractC0557j abstractC0557j) {
            C3150a.this = r1;
            this.f13137a = textSticker;
            this.f13138b = abstractC0557j;
        }

        @Override // p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a
        /* renamed from: a */
        public void mo16019a() {
            EditFragment.m9032U(this.f13138b, this.f13137a);
        }

        @Override // p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a
        /* renamed from: b */
        public void mo16018b() {
            TextSticker textSticker = C3150a.this.f13136e;
            if (textSticker == null || textSticker == this.f13137a) {
                return;
            }
            textSticker.setUsing(false);
            C3150a.this.f13136e = this.f13137a;
        }

        @Override // p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a
        /* renamed from: c */
        public void mo16017c() {
            C3150a.this.f13134c.remove(this.f13137a);
            C3150a.this.f13134c.add(this.f13137a);
        }

        @Override // p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a
        public void onDelete() {
            C3150a.this.f13134c.remove(this.f13137a);
        }
    }

    /* renamed from: a */
    public void m16023a(Context context, AbstractC0557j abstractC0557j, String str, ViewGroup viewGroup) {
        if (this.f13134c.size() > 0) {
            List<TextSticker> list = this.f13134c;
            if (!list.get(list.size() - 1).f20170a) {
                List<TextSticker> list2 = this.f13134c;
                list2.get(list2.size() - 1).m9007o();
            }
        }
        TextSticker textSticker = new TextSticker(context, str, viewGroup.getWidth() / 2, viewGroup.getHeight() / 2);
        textSticker.setOnStickerClickListener(new C3151a(textSticker, abstractC0557j));
        BitmapSticker bitmapSticker = this.f13135d;
        if (bitmapSticker != null) {
            bitmapSticker.setUsing(false);
        }
        viewGroup.addView(textSticker);
        this.f13136e = textSticker;
        this.f13134c.add(textSticker);
    }

    /* renamed from: b */
    public void m16022b(Activity activity, ViewGroup viewGroup, View view, int i, int i2, String str, String str2, boolean z, AbstractC3167b abstractC3167b) {
        Bitmap bitmap;
        BitmapSticker bitmapSticker = this.f13135d;
        if (bitmapSticker != null && bitmapSticker.m9041c()) {
            this.f13135d.setUsing(false);
        }
        TextSticker textSticker = this.f13136e;
        if (textSticker != null && textSticker.m8997y()) {
            this.f13136e.setUsing(false);
        }
        for (BitmapSticker bitmapSticker2 : this.f13133b) {
            if (bitmapSticker2.m9041c()) {
                bitmapSticker2.setUsing(false);
            }
        }
        for (TextSticker textSticker2 : this.f13134c) {
            if (textSticker2.m8997y()) {
                textSticker2.setUsing(false);
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        viewGroup.draw(new Canvas(createBitmap));
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        C3159a.m15989e(createBitmap);
        if (view.getWidth() > i || view.getHeight() > i2) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap2, i, i2, true);
            C3159a.m15989e(createBitmap2);
            bitmap = createScaledBitmap;
        } else {
            bitmap = createBitmap2;
        }
        C3128b.m16047g(activity, str, str2, bitmap, z, abstractC3167b);
    }
}

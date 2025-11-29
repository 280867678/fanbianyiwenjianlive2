package p063c.p219j.p220a.p224n.p228c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0546j;
import com.huantansheng.easyphotos.models.sticker.view.BitmapSticker;
import com.huantansheng.easyphotos.models.sticker.view.EditFragment;
import com.huantansheng.easyphotos.models.sticker.view.TextSticker;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.p224n.p228c.p229b.C3110a;
import p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a;
import p063c.p219j.p220a.p233q.p236c.AbstractC3125b;
import p063c.p219j.p220a.p233q.p236c.C3117a;

/* renamed from: c.j.a.n.c.a */
/* loaded from: classes.dex */
public class C3108a {

    /* renamed from: a */
    public static final ArrayList<C3110a> f13098a = new ArrayList<>();

    /* renamed from: b */
    public List<BitmapSticker> f13099b = new ArrayList();

    /* renamed from: c */
    public List<TextSticker> f13100c = new ArrayList();

    /* renamed from: d */
    public BitmapSticker f13101d;

    /* renamed from: e */
    public TextSticker f13102e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.n.c.a$a */
    /* loaded from: classes.dex */
    public class C3109a implements AbstractC3112a {

        /* renamed from: a */
        final /* synthetic */ TextSticker f13103a;

        /* renamed from: b */
        final /* synthetic */ AbstractC0546j f13104b;

        C3109a(TextSticker textSticker, AbstractC0546j abstractC0546j) {
            C3108a.this = r1;
            this.f13103a = textSticker;
            this.f13104b = abstractC0546j;
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a
        /* renamed from: a */
        public void mo10542a() {
            EditFragment.m23093P(this.f13104b, this.f13103a);
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a
        /* renamed from: b */
        public void mo10543b() {
            TextSticker textSticker = C3108a.this.f13102e;
            if (textSticker == null || textSticker == this.f13103a) {
                return;
            }
            textSticker.setUsing(false);
            C3108a.this.f13102e = this.f13103a;
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a
        /* renamed from: c */
        public void mo10544c() {
            C3108a.this.f13100c.remove(this.f13103a);
            C3108a.this.f13100c.add(this.f13103a);
        }

        @Override // p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a
        public void onDelete() {
            C3108a.this.f13100c.remove(this.f13103a);
        }
    }

    /* renamed from: a */
    public void mo10540a(Context context, AbstractC0546j abstractC0546j, String str, ViewGroup viewGroup) {
        if (this.f13100c.size() > 0) {
            List<TextSticker> list = this.f13100c;
            if (!list.get(list.size() - 1).f19984a) {
                List<TextSticker> list2 = this.f13100c;
                list2.get(list2.size() - 1).mo18672o();
            }
        }
        TextSticker textSticker = new TextSticker(context, str, viewGroup.getWidth() / 2, viewGroup.getHeight() / 2);
        textSticker.setOnStickerClickListener(new C3109a(textSticker, abstractC0546j));
        BitmapSticker bitmapSticker = this.f13101d;
        if (bitmapSticker != null) {
            bitmapSticker.setUsing(false);
        }
        viewGroup.addView(textSticker);
        this.f13102e = textSticker;
        this.f13100c.add(textSticker);
    }

    /* renamed from: b */
    public void mo10541b(Activity activity, ViewGroup viewGroup, View view, int i, int i2, String str, String str2, boolean z, AbstractC3125b abstractC3125b) {
        Bitmap bitmap;
        BitmapSticker bitmapSticker = this.f13101d;
        if (bitmapSticker != null && bitmapSticker.mo18651c()) {
            this.f13101d.setUsing(false);
        }
        TextSticker textSticker = this.f13102e;
        if (textSticker != null && textSticker.mo18679y()) {
            this.f13102e.setUsing(false);
        }
        for (BitmapSticker bitmapSticker2 : this.f13099b) {
            if (bitmapSticker2.mo18651c()) {
                bitmapSticker2.setUsing(false);
            }
        }
        for (TextSticker textSticker2 : this.f13100c) {
            if (textSticker2.mo18679y()) {
                textSticker2.setUsing(false);
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        viewGroup.draw(new Canvas(createBitmap));
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        C3117a.m14776e(createBitmap);
        if (view.getWidth() > i || view.getHeight() > i2) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap2, i, i2, true);
            C3117a.m14776e(createBitmap2);
            bitmap = createScaledBitmap;
        } else {
            bitmap = createBitmap2;
        }
        C3086b.m14713f(activity, str, str2, bitmap, z, abstractC3125b);
    }
}

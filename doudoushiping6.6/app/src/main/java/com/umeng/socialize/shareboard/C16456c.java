package com.umeng.socialize.shareboard;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.p418c.C16308b;
import com.umeng.socialize.utils.C16504c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.umeng.socialize.shareboard.c */
/* loaded from: classes5.dex */
class C16456c {

    /* renamed from: a */
    private static String f51597a = "c";

    /* renamed from: b */
    private C16455b f51598b;

    public C16456c(C16455b bVar) {
        this.f51598b = bVar;
    }

    /* renamed from: a */
    public List<C16458d[][]> m22733a(List<C16458d> list) {
        int i;
        int i2 = this.f51598b.f51574D * 2;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        if (size < this.f51598b.f51574D) {
            C16458d[][] dVarArr = (C16458d[][]) Array.newInstance(C16458d.class, 1, size);
            for (int i4 = 0; i4 < list.size(); i4++) {
                dVarArr[0][i4] = list.get(i4);
            }
            arrayList.add(dVarArr);
            return arrayList;
        }
        int i5 = size / i2;
        int i6 = size % i2;
        if (i6 != 0) {
            int i7 = i6 / this.f51598b.f51574D;
            if (i6 % this.f51598b.f51574D == 0) {
                i3 = 0;
            }
            i = i7 + i3;
            i5++;
        } else {
            i = -1;
        }
        int i8 = 0;
        while (i8 < i5) {
            arrayList.add((C16458d[][]) Array.newInstance(C16458d.class, (i8 != i5 + (-1) || i == -1) ? 2 : i, this.f51598b.f51574D));
            i8++;
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < arrayList.size()) {
            C16458d[][] dVarArr2 = (C16458d[][]) arrayList.get(i9);
            int length = dVarArr2.length;
            int i11 = i10;
            int i12 = 0;
            while (i12 < length) {
                C16458d[] dVarArr3 = dVarArr2[i12];
                int i13 = i11;
                for (int i14 = 0; i14 < dVarArr3.length; i14++) {
                    if (i13 < size) {
                        dVarArr3[i14] = list.get(i13);
                    }
                    i13++;
                }
                i12++;
                i11 = i13;
            }
            i9++;
            i10 = i11;
        }
        return arrayList;
    }

    /* renamed from: a */
    public View m22735a(Context context, C16458d[][] dVarArr) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(48);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int i = 0;
        while (i < dVarArr.length) {
            linearLayout.addView(m22736a(context, dVarArr[i], i != 0));
            i++;
        }
        return linearLayout;
    }

    /* renamed from: a */
    private View m22736a(Context context, C16458d[] dVarArr, boolean z) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (z) {
            layoutParams.topMargin = m22738a(context, 20.0f);
        }
        linearLayout.setLayoutParams(layoutParams);
        for (C16458d dVar : dVarArr) {
            linearLayout.addView(m22737a(context, dVar));
        }
        return linearLayout;
    }

    /* renamed from: a */
    private View m22737a(Context context, final C16458d dVar) {
        String str;
        String str2 = "";
        LinearLayout linearLayout = new LinearLayout(context);
        int i = 0;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        if (dVar != null) {
            C16308b a = C16308b.m23283a(context);
            View inflate = LayoutInflater.from(context).inflate(a.m23280a("socialize_share_menu_item"), (ViewGroup) null);
            SocializeImageView socializeImageView = (SocializeImageView) inflate.findViewById(a.m23278b("socialize_image_view"));
            TextView textView = (TextView) inflate.findViewById(a.m23278b("socialize_text_view"));
            if (this.f51598b.f51592s == 0 || this.f51598b.f51590q == C16455b.f51568d) {
                socializeImageView.setPadding(0, 0, 0, 0);
            } else {
                socializeImageView.setBackgroundColor(this.f51598b.f51592s, this.f51598b.f51593t);
                socializeImageView.setBackgroundShape(this.f51598b.f51590q, this.f51598b.f51591r);
            }
            if (this.f51598b.f51595v != 0) {
                socializeImageView.setPressedColor(this.f51598b.f51595v);
            }
            try {
                str = dVar.f51602b;
            } catch (Exception unused) {
                SHARE_MEDIA share_media = dVar.f51606f;
                String share_media2 = share_media == null ? str2 : share_media.toString();
                String str3 = f51597a;
                C16504c.m22574c(str3, "fetch btn str failed,platform is:" + share_media2);
                str = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                textView.setText(dVar.f51602b);
            }
            textView.setGravity(17);
            try {
                i = C16308b.m23281a(context, "drawable", dVar.f51603c);
            } catch (Exception unused2) {
                SHARE_MEDIA share_media3 = dVar.f51606f;
                if (share_media3 != null) {
                    str2 = share_media3.toString();
                }
                String str4 = f51597a;
                C16504c.m22574c(str4, "fetch icon id failed,platform is:" + str2);
            }
            if (i != 0) {
                socializeImageView.setImageResource(i);
            }
            if (this.f51598b.f51594u != 0) {
                textView.setTextColor(this.f51598b.f51594u);
            }
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.umeng.socialize.shareboard.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SHARE_MEDIA share_media4 = dVar.f51606f;
                    if (C16456c.this.f51598b != null && C16456c.this.f51598b.m22765a() != null) {
                        C16456c.this.f51598b.m22765a().mo22600a(dVar, share_media4);
                    }
                }
            });
            linearLayout.addView(inflate);
        }
        return linearLayout;
    }

    /* renamed from: a */
    private int m22738a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}

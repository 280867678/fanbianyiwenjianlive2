package com.bytedance.sdk.openadsdk.dislike;

import a.b.a.h0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class TTDislikeListView extends ListView {

    /* renamed from: a  reason: collision with root package name */
    private k f2916a;

    /* renamed from: b  reason: collision with root package name */
    private AdapterView.OnItemClickListener f2917b;

    /* renamed from: c  reason: collision with root package name */
    private AdapterView.OnItemClickListener f2918c = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.1
        /* renamed from: ًًًٌٌٍَُُِّْْْٜٖٟٜٜٟٜٜٔٚٙٚٚ٘ٞٓٙٓٚٙٛ٘ٙٓٙٝ  reason: not valid java name and contains not printable characters */
        private static String m1933(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18179));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2762));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31106));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍٍَُُُُِِّّٕٜٖٖٕٜٕٜٜٖٟٗٓٛٞٙٗٔٓٝٗٛٓٛٔ٘  reason: not valid java name and contains not printable characters */
        private static int m1934(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 853320750;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            if (TTDislikeListView.this.getAdapter() == null || TTDislikeListView.this.getAdapter().getItem(i2) == null || !(TTDislikeListView.this.getAdapter().getItem(i2) instanceof FilterWord)) {
                throw new IllegalArgumentException(m1933("䝢મ秣ﾏ䝷ય称骏⑭嗈➺óᣆ銱㞸ﾹ䝪દ秶ﾚ䝱ઝ秭ﾍ䝧").intern());
            }
            FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i2);
            if (!filterWord.hasSecondOptions()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(filterWord);
                if (TTDislikeListView.this.f2916a != null) {
                    d.a(TTDislikeListView.this.f2916a, arrayList);
                }
            }
            try {
                if (TTDislikeListView.this.f2917b != null) {
                    TTDislikeListView.this.f2917b.onItemClick(adapterView, view, i2, j2);
                }
            } catch (Throwable unused) {
            }
        }
    };

    public TTDislikeListView(Context context) {
        super(context);
        a();
    }

    /* renamed from: ٌٌٍٍٍَُُّْٟٖٜٕٕٖٜٖٛٞٝٝٗٙٔٗٔ٘ٝٓٓٔٙٙٚٝٛٚٝٛ  reason: not valid java name and contains not printable characters */
    private static String m1931(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56017));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22081));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28548));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ُِِِّّْْٟٖٟٜٕٟٕٟٕٜٗٗٞٛٛ٘ٝٝٚٙٛ٘ٗٔٚٞٝٛٛٛٚ٘  reason: not valid java name and contains not printable characters */
    private static int m1932(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1815808084;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void setMaterialMeta(k kVar) {
        this.f2916a = kVar;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(@h0 AdapterView.OnItemClickListener onItemClickListener) {
        this.f2917b = onItemClickListener;
    }

    private void a() {
        super.setOnItemClickListener(this.f2918c);
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}

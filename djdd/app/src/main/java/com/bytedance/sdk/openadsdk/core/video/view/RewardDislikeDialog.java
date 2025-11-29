package com.bytedance.sdk.openadsdk.core.video.view;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class RewardDislikeDialog extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private View f2680a;

    /* renamed from: b  reason: collision with root package name */
    private TTDislikeListView f2681b;

    /* renamed from: c  reason: collision with root package name */
    private TTDislikeListView f2682c;

    /* renamed from: d  reason: collision with root package name */
    private RelativeLayout f2683d;

    /* renamed from: e  reason: collision with root package name */
    private View f2684e;

    /* renamed from: f  reason: collision with root package name */
    private c.b f2685f;

    /* renamed from: g  reason: collision with root package name */
    private c.b f2686g;

    /* renamed from: h  reason: collision with root package name */
    private k f2687h;

    /* renamed from: i  reason: collision with root package name */
    private a f2688i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f2689j;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٌَََُُُِّّْْٜٟٖٕٟٕٖٖٓٙٓ٘ٛ٘ٛٝ٘ٝٚ٘٘ٓٛٝٛ  reason: not valid java name and contains not printable characters */
        private static String m1799(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62115));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40965));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19146));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍَُُُُُِِّّّْْٕٕٕٟٖٜٕٟٚٛٚٞٚٝٗٙٝٗٔٙ  reason: not valid java name and contains not printable characters */
        private static int m1800(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 303780711;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(int i2, FilterWord filterWord);

        void a(View view);

        void b(View view);

        void c(View view);
    }

    public RewardDislikeDialog(@g0 Context context, @g0 k kVar) {
        this(context);
        this.f2687h = kVar;
        c();
    }

    private void d() {
        this.f2683d = (RelativeLayout) this.f2680a.findViewById(z.e(getContext(), m1790("簔ȹ\u08d4ﾛ簉Ⱦࣧﾖ簋Ȩ\u08d4ﾋ簉ȹࣧﾚ簿Ȯࣤﾑ簔Ȩࣥﾋ").intern()));
        this.f2684e = this.f2680a.findViewById(z.e(getContext(), m1790("簔ȹ\u08d4ﾛ簉Ⱦࣧﾖ簋Ȩ\u08d4ﾓ簉ȣ࣮ￎ").intern()));
        this.f2680a.findViewById(z.e(getContext(), m1790("簔ȹ\u08d4ﾛ簉Ⱦࣧﾖ簋Ȩ\u08d4ﾗ簅Ȭ࣯ﾚ簒Ȓࣩﾞ簃Ȧ").intern())).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.2
            /* renamed from: ًٍٍَََُُِِِّّّْْْٜٖٟٖٜٜٖٔٝٛٓٓٝٝٛ٘ٓٔٛٙٓٚٙ  reason: not valid java name and contains not printable characters */
            private static int m1793(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 347403271;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍٍٍٍََََُِّْْْٜٖٕٖٜٔٝٛٔٚٝٙٔ٘ٗ٘ٔٗٗٛٔٓ  reason: not valid java name and contains not printable characters */
            private static String m1794(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34425));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19874));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61653));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RewardDislikeDialog.this.e();
                if (RewardDislikeDialog.this.f2688i != null) {
                    RewardDislikeDialog.this.f2688i.c(view);
                }
            }
        });
        this.f2681b = (TTDislikeListView) this.f2680a.findViewById(z.e(getContext(), m1790("簔ȹ\u08d4ﾙ簉ȡ࣮ﾍ簿Ⱥࣤﾍ簄Ⱦ\u08d4ﾓ簖").intern()));
        this.f2681b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.3
            /* renamed from: ًًًًًًٌٌٍَُِْٟٕٟٕٟٟٜٖٙٚ٘ٗٓٓٛٛٚٛ٘ٗٞٓ٘ٗٓٗٛ  reason: not valid java name and contains not printable characters */
            private static String m1795(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42132));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 18300));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 16735));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٍَُِِِّّّْْٟٕٕٖٕٜٖٟٜٜٜٛٔٓٗٓ٘ٔٗٞٚٛٞٙ  reason: not valid java name and contains not printable characters */
            private static int m1796(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1341103424;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                try {
                    FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i2);
                    if (filterWord.hasSecondOptions()) {
                        RewardDislikeDialog.this.a(filterWord);
                        if (RewardDislikeDialog.this.f2688i != null) {
                            RewardDislikeDialog.this.f2688i.a(i2, filterWord);
                            return;
                        }
                        return;
                    }
                } catch (Throwable unused) {
                }
                if (RewardDislikeDialog.this.f2688i != null) {
                    try {
                        RewardDislikeDialog.this.f2688i.a(i2, RewardDislikeDialog.this.f2687h.L().get(i2));
                    } catch (Throwable unused2) {
                    }
                }
                RewardDislikeDialog.this.b();
            }
        });
        this.f2682c = (TTDislikeListView) this.f2680a.findViewById(z.e(getContext(), m1790("簔ȹ\u08d4ﾙ簉ȡ࣮ﾍ簿Ⱥࣤﾍ簄Ⱦ\u08d4ﾓ簖Ȓࣸﾚ簃Ȣࣥﾛ").intern()));
        this.f2682c.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.4
            /* renamed from: ًًًًٌٍََََََُْْْٜٟٖٕٖٗٗٚٞٚٙٙٙٛٚٞٙٗٞٛٓٞٞٞ  reason: not valid java name and contains not printable characters */
            private static int m1797(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1137662542;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍََََُُُُُِِِْْٖٕٟٜٖٜٕٖ٘ٔٝ٘ٝ٘ٗٓٞٔٗ  reason: not valid java name and contains not printable characters */
            private static String m1798(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27751));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 20387));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 65254));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (RewardDislikeDialog.this.f2688i != null) {
                    try {
                        RewardDislikeDialog.this.f2688i.a(i2, (FilterWord) adapterView.getAdapter().getItem(i2));
                    } catch (Throwable unused) {
                    }
                }
                RewardDislikeDialog.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        RelativeLayout relativeLayout = this.f2683d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.f2684e;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f2681b;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        c.b bVar = this.f2686g;
        if (bVar != null) {
            bVar.a();
        }
        TTDislikeListView tTDislikeListView2 = this.f2682c;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    /* renamed from: ٌٍَُُِّّْْْٟٕٖٜٜٜٜٟٜٖٖٔٝٞٞٝٞٙٚٝٞٞٓٝٝٛٓٗٚ  reason: not valid java name and contains not printable characters */
    private static int m1789(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1582195706);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍُّْْْْْٜٜٜٜٜٜٔ٘ٓٙٙٔٞٝ٘ٝٞٓٝٚٓٓٛٙ٘ٔٓ  reason: not valid java name and contains not printable characters */
    private static String m1790(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31840));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 589));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2187));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void setCallback(a aVar) {
        this.f2688i = aVar;
    }

    private void c() {
        if (this.f2687h != null) {
            LayoutInflater from = LayoutInflater.from(getContext());
            this.f2685f = new c.b(from, this.f2687h.L());
            this.f2681b.setAdapter((ListAdapter) this.f2685f);
            this.f2686g = new c.b(from, new ArrayList());
            this.f2686g.a(false);
            this.f2682c.setAdapter((ListAdapter) this.f2686g);
            this.f2681b.setMaterialMeta(this.f2687h);
            this.f2682c.setMaterialMeta(this.f2687h);
        }
    }

    public void b() {
        setVisibility(8);
        this.f2689j = false;
        a aVar = this.f2688i;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    private void a(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.view.RewardDislikeDialog.1
            /* renamed from: ٌٍٍٍََََُُِِِِِّّّْٖٜٜٖٜٓٛ٘ٞٛٙٚ٘ٗٓٚٗٚ٘ٝٓ  reason: not valid java name and contains not printable characters */
            private static int m1791(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 273303681;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٌٌٌٌٍََُُِِِّّْْْٟٖٜٟٖٜٟٖٟٚٔٗٚٝٓٓٓٓ  reason: not valid java name and contains not printable characters */
            private static String m1792(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1420));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 16612));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61431));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RewardDislikeDialog.this.b();
            }
        });
        setBackgroundColor(Color.parseColor(m1790("籃ɵ\u08bbￏ籐ɽ\u08bbￏ籐").intern()));
        this.f2680a = LayoutInflater.from(context).inflate(z.f(context, m1790("簔ȹ\u08d4ﾛ簉Ⱦࣧﾖ簋Ȩ\u08d4ﾛ簉Ȭࣧﾐ簇Ȓࣧﾞ簙Ȣࣾﾋ").intern()), (ViewGroup) this, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = ag.c(getContext(), 20.0f);
        layoutParams.rightMargin = ag.c(getContext(), 20.0f);
        this.f2680a.setLayoutParams(layoutParams);
        this.f2680a.setClickable(true);
        d();
        c();
    }

    public RewardDislikeDialog(@g0 Context context) {
        this(context, (AttributeSet) null);
    }

    public RewardDislikeDialog(@g0 Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardDislikeDialog(@g0 Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2689j = false;
        a(context, attributeSet);
    }

    public void a() {
        if (this.f2680a.getParent() == null) {
            addView(this.f2680a);
        }
        e();
        setVisibility(0);
        this.f2689j = true;
        a aVar = this.f2688i;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FilterWord filterWord) {
        if (filterWord != null) {
            c.b bVar = this.f2686g;
            if (bVar != null) {
                bVar.a(filterWord.getOptions());
            }
            RelativeLayout relativeLayout = this.f2683d;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            View view = this.f2684e;
            if (view != null) {
                view.setVisibility(0);
            }
            TTDislikeListView tTDislikeListView = this.f2681b;
            if (tTDislikeListView != null) {
                tTDislikeListView.setVisibility(8);
            }
            TTDislikeListView tTDislikeListView2 = this.f2682c;
            if (tTDislikeListView2 != null) {
                tTDislikeListView2.setVisibility(0);
            }
        }
    }
}

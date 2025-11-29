package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTDislikeDialogDefault.java */
/* loaded from: classes.dex */
public class c extends TTDislikeDialogAbstract {

    /* renamed from: a  reason: collision with root package name */
    private TTDislikeListView f2927a;

    /* renamed from: b  reason: collision with root package name */
    private TTDislikeListView f2928b;

    /* renamed from: c  reason: collision with root package name */
    private RelativeLayout f2929c;

    /* renamed from: d  reason: collision with root package name */
    private View f2930d;

    /* renamed from: e  reason: collision with root package name */
    private b f2931e;

    /* renamed from: f  reason: collision with root package name */
    private b f2932f;

    /* renamed from: g  reason: collision with root package name */
    private k f2933g;

    /* renamed from: h  reason: collision with root package name */
    private a f2934h;

    /* compiled from: TTDislikeDialogDefault.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًُُّّّّْْْْٜٟٖٟٕٜٜ٘ٚٛٞٞٚٙٛٞٔٚٚٚٗٗٗٚٓٛٝ  reason: not valid java name and contains not printable characters */
        private static String m1953(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4848));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24105));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24189));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍََُُُِِّٟٜٟٖٟٕٖٕٕٕ٘٘٘ٚٙٛٙٛٙٝٓٔٞٛٝٞٔٞ  reason: not valid java name and contains not printable characters */
        private static int m1954(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-698085011);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void a(int i2, FilterWord filterWord);

        void b();

        void c();
    }

    /* compiled from: TTDislikeDialogDefault.java */
    /* loaded from: classes.dex */
    public static class b extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f2940a = true;

        /* renamed from: b  reason: collision with root package name */
        private final List<FilterWord> f2941b;

        /* renamed from: c  reason: collision with root package name */
        private final LayoutInflater f2942c;

        /* compiled from: TTDislikeDialogDefault.java */
        /* loaded from: classes.dex */
        private static class a {

            /* renamed from: a  reason: collision with root package name */
            TextView f2943a;

            /* renamed from: b  reason: collision with root package name */
            ImageView f2944b;

            private a() {
            }

            /* renamed from: ٍٍََُُُّّّْْْٖٖٖٜٖٟٖٕٞٛٛٞٓٔٗ٘ٔٔٙ٘ٔٓٚٚٚٗٗ  reason: not valid java name and contains not printable characters */
            private static String m1957(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 61085));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 11081));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 2114));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍٍُِِِّّٟٖٕٕٖٕٖٕٕٟٙٚ٘ٞٚ٘ٞٞٛٞٞٛٓٛٙٚٓٚٙ  reason: not valid java name and contains not printable characters */
            private static int m1958(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1444152082;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        }

        public b(LayoutInflater layoutInflater, List<FilterWord> list) {
            this.f2941b = list;
            this.f2942c = layoutInflater;
        }

        /* renamed from: ًًًًٌٌٍٍََُُُُّّّْٕٕٕٟٕٖٜٜٖٜٕٟٜٞٞٙٔٓٛٔٙٗ  reason: not valid java name and contains not printable characters */
        private static String m1955(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28479));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47386));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59467));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌَََُِِِّّّّّْْٕٟٟٕٕٓ٘٘ٞٗٓٗ٘ٗٝٛٓٔٙ٘ٞٚٔٚ  reason: not valid java name and contains not printable characters */
        private static int m1956(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1041410927);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(boolean z) {
            this.f2940a = z;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<FilterWord> list = this.f2941b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            return this.f2941b.get(i2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            if (view == null) {
                aVar = new a();
                LayoutInflater layoutInflater = this.f2942c;
                view2 = layoutInflater.inflate(z.f(layoutInflater.getContext(), m1955("潋륮\ue814ﾛ潖륻\ue827ﾐ潘륅\ue827ﾖ潌륮\ue83dﾖ潚륭\ue814ﾖ潋륿\ue826").intern()), viewGroup, false);
                aVar.f2943a = (TextView) view2.findViewById(z.e(this.f2942c.getContext(), m1955("潋륮\ue814ﾖ潋륿\ue826ﾠ潋륬").intern()));
                aVar.f2944b = (ImageView) view2.findViewById(z.e(this.f2942c.getContext(), m1955("潋륮\ue814ﾖ潋륿\ue826ﾠ潞륨\ue839ﾐ潈").intern()));
                view2.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
                view2 = view;
            }
            FilterWord filterWord = this.f2941b.get(i2);
            aVar.f2943a.setText(filterWord.getName());
            if (i2 != this.f2941b.size() - 1) {
                aVar.f2943a.setBackgroundResource(z.d(this.f2942c.getContext(), m1955("潋륮\ue814ﾛ潖륩\ue827ﾖ潔륿\ue814ﾒ潖륾\ue82fﾓ潚륅\ue838ﾚ潓륿\ue83fﾐ潍").intern()));
            } else {
                aVar.f2943a.setBackgroundResource(z.d(this.f2942c.getContext(), m1955("潋륮\ue814ﾛ潖륩\ue827ﾖ潔륿\ue814ﾝ潐륮\ue83fﾐ潒륅\ue838ﾚ潓륿\ue83fﾐ潍").intern()));
            }
            if (this.f2940a && i2 == 0) {
                aVar.f2943a.setBackgroundResource(z.d(this.f2942c.getContext(), m1955("潋륮\ue814ﾛ潖륩\ue827ﾖ潔륿\ue814ﾋ潐륪\ue814ﾌ潚륶\ue82eﾋ潐륨").intern()));
            }
            if (filterWord.hasSecondOptions()) {
                aVar.f2944b.setVisibility(0);
            } else {
                aVar.f2944b.setVisibility(8);
            }
            return view2;
        }

        public void a(List<FilterWord> list) {
            if (list != null && !list.isEmpty()) {
                this.f2941b.clear();
                this.f2941b.addAll(list);
                notifyDataSetChanged();
            }
        }

        public void a() {
            this.f2941b.clear();
            notifyDataSetChanged();
        }
    }

    public c(Context context, k kVar) {
        super(context, z.g(context, m1942("겪\ue20dၯﾛ겷\ue20aၜﾖ겵\ue21cၴﾖ겿\ue215ၟﾘ").intern()));
        this.f2933g = kVar;
    }

    /* renamed from: ًًًٌٌٍٍَُُِّّّّْٜٜٖٕٕٟٟٜٚٚٝ٘ٝٚٚٙٔ٘ٗٙٗٞٗٙ  reason: not valid java name and contains not printable characters */
    private static int m1941(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1398144739;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌَََُُُُِِّّْْْْٜٜٟٜٞٛٛٙٚ٘ٔٝٚٓٚٔٙٚٛ  reason: not valid java name and contains not printable characters */
    private static String m1942(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44254));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57977));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4144));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public int getLayoutId() {
        return z.f(getContext(), m1942("겪\ue20dၯﾛ겷\ue20aၜﾖ겵\ue21cၯﾛ겷\ue218ၜﾐ겹\ue226ၜﾞ겧\ue216၅ﾋ").intern());
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(ag.b(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public int[] getTTDislikeListViewIds() {
        return new int[]{z.e(getContext(), m1942("겪\ue20dၯﾙ겷\ue215ၕﾍ겁\ue20eၟﾍ겺\ue20aၯﾓ겨").intern()), z.e(getContext(), m1942("겪\ue20dၯﾙ겷\ue215ၕﾍ겁\ue20eၟﾍ겺\ue20aၯﾓ겨\ue226၃ﾚ경\ue216ၞﾛ").intern())};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        a();
        a(getContext());
        b();
        setMaterialMeta(this.f2933g);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        c();
    }

    private void b() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.1
            /* renamed from: ٌٌٍٍٍَََُُِْٖٜٟٟٟٟٕٜٜٟٓٝٗٙٚٝٗٔٚٞ٘ٙٞٔٙٗٝٔ  reason: not valid java name and contains not printable characters */
            private static int m1943(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1627366483);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍٍُُّّّّْْْٖٕٖٜٟٜٚٔٞٞٝٗٚٞ٘ٙٓٓٙٔٓ٘ٓ٘٘ٝ٘  reason: not valid java name and contains not printable characters */
            private static String m1944(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22875));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 17737));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58455));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (c.this.f2934h != null) {
                    c.this.f2934h.a();
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.2
            /* renamed from: ًًٌٌََََُُِّّْْٖٖٕٕٜٖٕٟٜ٘ٚٙٛٚٓٙٚٞ٘ٗٛٝٛٓٙ  reason: not valid java name and contains not printable characters */
            private static String m1945(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 55789));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 44514));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 52666));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٌٍٍٍْْٜٜٜٟٟٟٕٙٓٓٚ٘ٗٙٙٔ٘ٗٞٝٓٚٚٔٓ٘٘  reason: not valid java name and contains not printable characters */
            private static int m1946(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 893456366;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (c.this.f2934h != null) {
                    c.this.f2934h.b();
                }
            }
        });
        this.f2931e = new b(getLayoutInflater(), this.f2933g.L());
        this.f2927a.setAdapter((ListAdapter) this.f2931e);
        this.f2932f = new b(getLayoutInflater(), new ArrayList());
        this.f2932f.a(false);
        this.f2928b.setAdapter((ListAdapter) this.f2932f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        RelativeLayout relativeLayout = this.f2929c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.f2930d;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f2927a;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        b bVar = this.f2932f;
        if (bVar != null) {
            bVar.a();
        }
        TTDislikeListView tTDislikeListView2 = this.f2928b;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    public void a(k kVar) {
        b bVar = this.f2931e;
        if (bVar != null && kVar != null) {
            this.f2933g = kVar;
            bVar.a(this.f2933g.L());
            setMaterialMeta(this.f2933g);
        }
    }

    public void a(a aVar) {
        this.f2934h = aVar;
    }

    private void a() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.y = 50;
            window.setAttributes(attributes);
        }
    }

    private void a(Context context) {
        this.f2929c = (RelativeLayout) findViewById(z.e(getContext(), m1942("겪\ue20dၯﾛ겷\ue20aၜﾖ겵\ue21cၯﾋ겷\ue20dၜﾚ겁\ue21aၟﾑ겪\ue21cၞﾋ").intern()));
        this.f2930d = findViewById(z.e(getContext(), m1942("겪\ue20dၯﾛ겷\ue20aၜﾖ겵\ue21cၯﾓ겷\ue217ၕￎ").intern()));
        findViewById(z.e(getContext(), m1942("겪\ue20dၯﾛ겷\ue20aၜﾖ겵\ue21cၯﾗ겻\ue218ၔﾚ견\ue226ၒﾞ경\ue212").intern())).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.3
            /* renamed from: ًًٌٌٍٍَُِِِّّّّّْْْٟٟٕٖٓٝٛٔٝٝٚٓٛٓٝٔٝٔٛٔٛ  reason: not valid java name and contains not printable characters */
            private static String m1947(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 23026));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 18875));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 23793));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍَُُِْْْْٟٟٖٟٖٕٕٙٙٔٞٛٞٛٗٝٗٝٓٚ٘ٙٞٓٞٝٞٗ  reason: not valid java name and contains not printable characters */
            private static int m1948(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1811558296;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.c();
                if (c.this.f2934h != null) {
                    c.this.f2934h.c();
                }
            }
        });
        this.f2927a = (TTDislikeListView) findViewById(z.e(getContext(), m1942("겪\ue20dၯﾙ겷\ue215ၕﾍ겁\ue20eၟﾍ겺\ue20aၯﾓ겨").intern()));
        this.f2927a.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.4
            /* renamed from: ًًٌٌٌٍٍََِِِّّّٜٟٜٜٖٖٜٕٖٖٝٚٓٞٞٛٔٚٔٙٔٞٛٝٙ  reason: not valid java name and contains not printable characters */
            private static String m1949(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 20529));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 27402));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 62723));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍََُِِِِّّْْْٜٕٕٕٟٜٜٕٜٜٜٖٜٓٓٓٛٓٔٙٚٝٔٚٗ  reason: not valid java name and contains not printable characters */
            private static int m1950(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-6952280);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                try {
                    FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i2);
                    if (filterWord.hasSecondOptions()) {
                        c.this.a(filterWord);
                        if (c.this.f2934h != null) {
                            c.this.f2934h.a(i2, filterWord);
                            return;
                        }
                        return;
                    }
                } catch (Throwable unused) {
                }
                if (c.this.f2934h != null) {
                    try {
                        c.this.f2934h.a(i2, c.this.f2933g.L().get(i2));
                    } catch (Throwable unused2) {
                    }
                }
                c.this.dismiss();
            }
        });
        this.f2928b = (TTDislikeListView) findViewById(z.e(getContext(), m1942("겪\ue20dၯﾙ겷\ue215ၕﾍ겁\ue20eၟﾍ겺\ue20aၯﾓ겨\ue226၃ﾚ경\ue216ၞﾛ").intern()));
        this.f2928b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.5
            /* renamed from: ًًًٌٍََََُُُُِّّّْْٟٖٟٖٖٜٕٖٖ٘ٝٙٛٚٙٛٗٞٓٔٓ  reason: not valid java name and contains not printable characters */
            private static String m1951(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 54299));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55955));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 38269));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍٍٍٍٍٍَََََُُُُُِّْْٟٟٟٟٖٞٚٓٔ٘ٚٝٓٔٝٙ٘  reason: not valid java name and contains not printable characters */
            private static int m1952(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1778429711;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (c.this.f2934h != null) {
                    try {
                        c.this.f2934h.a(i2, (FilterWord) adapterView.getAdapter().getItem(i2));
                    } catch (Throwable unused) {
                    }
                }
                c.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FilterWord filterWord) {
        if (filterWord != null) {
            b bVar = this.f2932f;
            if (bVar != null) {
                bVar.a(filterWord.getOptions());
            }
            RelativeLayout relativeLayout = this.f2929c;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            View view = this.f2930d;
            if (view != null) {
                view.setVisibility(0);
            }
            TTDislikeListView tTDislikeListView = this.f2927a;
            if (tTDislikeListView != null) {
                tTDislikeListView.setVisibility(8);
            }
            TTDislikeListView tTDislikeListView2 = this.f2928b;
            if (tTDislikeListView2 != null) {
                tTDislikeListView2.setVisibility(0);
            }
        }
    }
}

package com.bytedance.sdk.openadsdk;

import a.b.a.g0;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class TTDislikeDialogAbstract extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    private View f1557a;

    /* renamed from: b  reason: collision with root package name */
    private k f1558b;

    public TTDislikeDialogAbstract(@g0 Context context) {
        super(context);
    }

    private void a() {
        if (!(this.f1558b == null || this.f1557a == null)) {
            int[] tTDislikeListViewIds = getTTDislikeListViewIds();
            if (tTDislikeListViewIds == null || tTDislikeListViewIds.length <= 0) {
                throw new IllegalArgumentException(m851("쌙狉⽵ﾓ쌔狋⽣濶嬄₷Ꝯ뇅뤇趬ꓱ瑁밓狴⽒ﾻ쌔狓⽪ﾖ쌖狅⽊ﾖ쌎狔⽐ﾖ쌘狗").intern());
            }
            for (int i2 : tTDislikeListViewIds) {
                View findViewById = this.f1557a.findViewById(i2);
                if (findViewById == null) {
                    throw new IllegalArgumentException(m851("쌚狅⽲ﾫ쌩狤⽯ﾌ쌑狉⽭ﾚ쌱狉⽵ﾋ쌫狉⽣ﾈ쌴狄⽵鰯賦Ф⽯ﾛꄃ㲭紶ﾉ쌔狅⽱ó䢊᩠䣣").intern());
                } else if (findViewById instanceof TTDislikeListView) {
                    ((TTDislikeListView) findViewById).setMaterialMeta(this.f1558b);
                } else {
                    throw new IllegalArgumentException(m851("쌚狅⽲ﾫ쌩狤⽯ﾌ쌑狉⽭ﾚ쌱狉⽵ﾋ쌫狉⽣ﾈ쌴狄⽵鶁配Ф⽰ﾖ쌘狗卽꡴鱿Ⲙ퀊琈\uabbdᕅ").intern());
                }
            }
        }
    }

    /* renamed from: ٌٍٍٍََُُِّّّٟٖٖٕٟٜٖٕٟ٘ٞٛٛٚٓٚٔٗٛٚٔٓٔٗٙٓٚٗ  reason: not valid java name and contains not printable characters */
    private static String m851(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50045));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29344));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12038));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍٍَُُُِّّْْْٖٟٜٖٖٕٔ٘ٗٝ٘ٔٛٗٙٗٔٓٛٛٚٞٙٞٝ  reason: not valid java name and contains not printable characters */
    private static int m852(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1762310421;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public abstract int getLayoutId();

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract int[] getTTDislikeListViewIds();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1557a = LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) null);
        if (this.f1557a != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            View view = this.f1557a;
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            setContentView(view, layoutParams);
            a();
            return;
        }
        throw new IllegalArgumentException(m851("쌚狅⽲ﾳ쌜狙⽩ﾊ쌉狩⽢ꇼ鼽ᜧ懰ﾖ쌙⅏꿻ꃽ鵅趬ꓱ霿꒘").intern());
    }

    public void setMaterialMeta(k kVar) {
        this.f1558b = kVar;
        a();
    }

    public TTDislikeDialogAbstract(@g0 Context context, int i2) {
        super(context, i2);
    }
}

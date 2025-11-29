package com.cxw.hv_lf.p013ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lf.R$string;
import com.cxw.hv_lf.adapter.ActorPicAdapter;
import com.cxw.hv_lf.bean.LfEntity;
import com.cxw.hv_lf.databinding.LfActivityActorDetailBinding;
import com.cxw.hv_lf.net.LfViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1555k1;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2090yw;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lf.ui.InfoActivity */
/* loaded from: classes4.dex */
public final class InfoActivity extends BaseActivity<LfViewModel, LfActivityActorDetailBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.cxw.hv_lf.ui.InfoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<LfEntity.ActorInfoItem> {
        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final LfEntity.ActorInfoItem invoke() {
            return (LfEntity.ActorInfoItem) InfoActivity.this.getIntent().getParcelableExtra("Info");
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.InfoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<ActorPicAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorPicAdapter invoke() {
            return new ActorPicAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.OooO0OO(-1);
        oo000o.OooOO0O(true);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        LfActivityActorDetailBinding OooO0Oo = OooO0Oo();
        if (OooOO0O().getPhoto().length() > 0) {
            RecyclerView recyclerView = OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(recyclerView, "rv");
            CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this) { // from class: com.cxw.hv_lf.ui.InfoActivity$initView$$inlined$with$lambda$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            }, OooOO0o(), false, 4, null);
            OooOO0o().Ooooooo(OooOO0O().getPhotoUrl());
            OooOO0o().OoooOoo(C1832rt.OooOoO(C1801qy.OoooO0(OooOO0O().getPhoto(), new String[]{","}, false, 0, 6, null)));
        }
        TextView textView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(textView, "actorInfo");
        C2090yw ywVar = C2090yw.OooO00o;
        String string = getResources().getString(R$string.m51fl_actor_info);
        C1907tw.OooO0Oo(string, "resources.getString(R.string.m51fl_actor_info)");
        String format = String.format(string, Arrays.copyOf(new Object[]{OooOO0O().getTitle(), C1555k1.OooO00o.OooO00o(OooOO0O().getCreatedTime(), "yyyy-MM-dd"), OooOO0O().getAddress(), OooOO0O().getAge(), OooOO0O().getFaceLevel(), OooOO0O().getPrice(), OooOO0O().getServerList()}, 7));
        C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
        textView.setText(format);
        TextView textView2 = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(textView2, "contactInfo");
        C2090yw ywVar2 = C2090yw.OooO00o;
        String string2 = getResources().getString(R$string.m51fl_contact_info);
        C1907tw.OooO0Oo(string2, "resources.getString(R.string.m51fl_contact_info)");
        String format2 = String.format(string2, Arrays.copyOf(new Object[]{OooOO0O().getQq(), OooOO0O().getWechat(), OooOO0O().getPhone(), OooOO0O().getAddress()}, 4));
        C1907tw.OooO0Oo(format2, "java.lang.String.format(format, *args)");
        textView2.setText(format2);
        TextView textView3 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView3, "des");
        textView3.setText(OooOO0O().getDescd());
    }

    public final LfEntity.ActorInfoItem OooOO0O() {
        return (LfEntity.ActorInfoItem) this.OooO0oO.getValue();
    }

    public final ActorPicAdapter OooOO0o() {
        return (ActorPicAdapter) this.OooO0oo.getValue();
    }
}

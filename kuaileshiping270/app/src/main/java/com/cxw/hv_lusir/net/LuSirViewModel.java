package com.cxw.hv_lusir.net;

import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.base.viewmodel.BaseViewModel;
import com.cxw.hv_lusir.bean.AppInfoEntity;
import com.cxw.hv_lusir.bean.AuthorEntity;
import com.cxw.hv_lusir.bean.AvSortEntity;
import com.cxw.hv_lusir.bean.BaseEntity;
import com.cxw.hv_lusir.bean.VideoSortEntity;
import com.cxw.hv_lusir.bean.VideoUrlLineEntity;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1700o4;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1737p4;
import com.google.android.exoplayer2.util.C1804r0;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1985w0;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LuSirViewModel extends BaseViewModel {
    public MutableLiveData<AbstractC1948v0<BaseEntity>> OooO0O0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AppInfoEntity>> OooO0OO = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideoUrlLineEntity>> OooO0Oo = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AvSortEntity>> OooO0o0 = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<VideoSortEntity>> OooO0o = new MutableLiveData<>();
    public MutableLiveData<AbstractC1948v0<AuthorEntity>> OooO0oO = new MutableLiveData<>();

    @AbstractC1941uu(m952c = "com.cxw.hv_lusir.net.LuSirViewModel$getLuSir$1", m951f = "LuSirViewModel.kt", m950l = {28}, m949m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1226av implements AbstractC2015wv<AbstractC1476hu<? super String>, Object> {
        public int OooO0Oo;
        public final /* synthetic */ Map OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Map map, AbstractC1476hu huVar) {
            super(1, huVar);
            this.OooO0o0 = map;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
            C1907tw.OooO0o0(huVar, "completion");
            return new OooO00o(this.OooO0o0, huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public final Object invoke(AbstractC1476hu<? super String> huVar) {
            return ((OooO00o) create(huVar)).invokeSuspend(C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            Object OooO0OO = C1726ou.OooO0OO();
            int i = this.OooO0Oo;
            if (i == 0) {
                C1868ss.OooO0O0(obj);
                AbstractC1700o4 OooO00o = C1737p4.OooO00o();
                long currentTimeMillis = System.currentTimeMillis();
                Map<String, Object> map = this.OooO0o0;
                this.OooO0Oo = 1;
                obj = OooO00o.OooO00o(currentTimeMillis, map, this);
                if (obj == OooO0OO) {
                    return OooO0OO;
                }
            } else if (i == 1) {
                C1868ss.OooO0O0(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
        public final /* synthetic */ int OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i) {
            super(1);
            this.OooO0o0 = i;
        }

        public final void OooO0O0(String str) {
            C1907tw.OooO0o0(str, "it");
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("errcode") == 0) {
                String OooO00o = C1804r0.OooO0Oo().OooO00o(C1519j1.OooO0Oo("ᎢᎡᎥᎧᎬᎢᎣᎠ\u13f6ᏳᏰᏴᏳᎭᏱᏱᎢᎬᎤᎦᎧᎧᏱᏳᏱᎧᎡᎣᎬᎤ\u13f7Ꭱ"), jSONObject.getString("data"));
                int i = this.OooO0o0;
                if (i == 0) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0o(), (BaseEntity) C1623m.OooO0O0(OooO00o, BaseEntity.class));
                } else if (i == 1) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0oo(), (VideoUrlLineEntity) C1623m.OooO0O0(OooO00o, VideoUrlLineEntity.class));
                } else if (i == 2) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0oO(), (VideoSortEntity) C1623m.OooO0O0(OooO00o, VideoSortEntity.class));
                } else if (i == 3) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0Oo(), (AvSortEntity) C1623m.OooO0O0(OooO00o, AvSortEntity.class));
                } else if (i == 4) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0OO(), (AuthorEntity) C1623m.OooO0O0(OooO00o, AuthorEntity.class));
                } else if (i == 9) {
                    C1907tw.OooO0Oo(OooO00o, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    C1985w0.OooO0Oo(LuSirViewModel.this.OooO0O0(), (AppInfoEntity) C1623m.OooO0O0(OooO00o, AppInfoEntity.class));
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
            OooO0O0(str);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(C2057y yVar) {
            C1907tw.OooO0o0(yVar, "it");
            C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
            OooO0O0(yVar);
            return C2122zs.OooO00o;
        }
    }

    public final MutableLiveData<AbstractC1948v0<AppInfoEntity>> OooO0O0() {
        return this.OooO0OO;
    }

    public final MutableLiveData<AbstractC1948v0<AuthorEntity>> OooO0OO() {
        return this.OooO0oO;
    }

    public final MutableLiveData<AbstractC1948v0<AvSortEntity>> OooO0Oo() {
        return this.OooO0o0;
    }

    public final MutableLiveData<AbstractC1948v0<BaseEntity>> OooO0o() {
        return this.OooO0O0;
    }

    public final void OooO0o0(Map<String, ? extends Object> map, int i) {
        C1907tw.OooO0o0(map, "map");
        C1268c.OooOO0(this, new OooO00o(map, null), new OooO0O0(i), OooO0OO.OooO0Oo, i == 1 || i == 9, null, 16, null);
    }

    public final MutableLiveData<AbstractC1948v0<VideoSortEntity>> OooO0oO() {
        return this.OooO0o;
    }

    public final MutableLiveData<AbstractC1948v0<VideoUrlLineEntity>> OooO0oo() {
        return this.OooO0Oo;
    }
}

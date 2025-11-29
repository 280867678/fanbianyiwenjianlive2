package com.cxw.hv_launch;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_launch.bean.InfoEntity;
import com.cxw.hv_launch.databinding.ActivityOpenScreenBinding;
import com.cxw.hv_launch.net.LaunchViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1264bw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1550jx;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1797qu;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2055xy;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2093yz;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.O0000000;
import com.google.android.exoplayer2.util.f20;
import com.google.android.exoplayer2.util.g20;
import com.google.android.exoplayer2.util.h00;
import com.google.android.exoplayer2.util.h20;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class OpenScreenActivity extends BaseActivity<LaunchViewModel, ActivityOpenScreenBinding> implements AbstractC2056xz {
    public final /* synthetic */ AbstractC2056xz OooO0oO = C2093yz.OooO00o();

    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends InfoEntity>> {

        /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2844OooO00o extends AbstractC1943uw implements AbstractC2015wv<InfoEntity, C2122zs> {

            @AbstractC1941uu(m952c = "com.cxw.hv_launch.OpenScreenActivity$createObserver$1$1$1", m951f = "OpenScreenActivity.kt", m950l = {65}, m949m = "invokeSuspend")
            /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o  reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public static final class C2845OooO00o extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
                public int OooO0Oo;
                public final /* synthetic */ InfoEntity OooO0o;

                @AbstractC1941uu(m952c = "com.cxw.hv_launch.OpenScreenActivity$createObserver$1$1$1$1", m951f = "OpenScreenActivity.kt", m950l = {42}, m949m = "invokeSuspend")
                /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o$OooO00o  reason: collision with other inner class name */
                /* loaded from: classes4.dex */
                public static final class C2846OooO00o extends AbstractC1226av implements AbstractC1227aw<Integer, AbstractC1476hu<? super C2122zs>, Object> {
                    public int OooO0Oo;

                    public C2846OooO00o(AbstractC1476hu huVar) {
                        super(2, huVar);
                    }

                    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
                        C1907tw.OooO0o0(huVar, "completion");
                        return new C2846OooO00o(huVar);
                    }

                    @Override // com.google.android.exoplayer2.util.AbstractC1227aw
                    public final Object invoke(Integer num, AbstractC1476hu<? super C2122zs> huVar) {
                        return ((C2846OooO00o) create(num, huVar)).invokeSuspend(C2122zs.OooO00o);
                    }

                    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                    public final Object invokeSuspend(Object obj) {
                        Object OooO0OO = C1726ou.OooO0OO();
                        int i = this.OooO0Oo;
                        if (i == 0) {
                            C1868ss.OooO0O0(obj);
                            this.OooO0Oo = 1;
                            if (h00.OooO00o(1000L, this) == OooO0OO) {
                                return OooO0OO;
                            }
                        } else if (i == 1) {
                            C1868ss.OooO0O0(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return C2122zs.OooO00o;
                    }
                }

                @AbstractC1941uu(m952c = "com.cxw.hv_launch.OpenScreenActivity$createObserver$1$1$1$2", m951f = "OpenScreenActivity.kt", m950l = {}, m949m = "invokeSuspend")
                /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o$OooO0O0 */
                /* loaded from: classes4.dex */
                public static final class OooO0O0 extends AbstractC1226av implements AbstractC1264bw<g20<? super Integer>, Throwable, AbstractC1476hu<? super C2122zs>, Object> {
                    public int OooO0Oo;

                    /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o$OooO0O0$OooO00o  reason: collision with other inner class name */
                    /* loaded from: classes4.dex */
                    public static final class C2847OooO00o extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
                        public C2847OooO00o() {
                            super(0);
                        }

                        public final void OooO0O0() {
                            C2845OooO00o oooO00o = C2845OooO00o.this;
                            OpenScreenActivity openScreenActivity = OpenScreenActivity.this;
                            C1795qs[] qsVarArr = {C1976vs.OooO00o("Update", oooO00o.OooO0o)};
                            Intent intent = new Intent(openScreenActivity, ModuleActivity.class);
                            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                            openScreenActivity.startActivity(intent);
                            OpenScreenActivity.this.finish();
                        }

                        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
                        public /* bridge */ /* synthetic */ C2122zs invoke() {
                            OooO0O0();
                            return C2122zs.OooO00o;
                        }
                    }

                    /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o$OooO0O0$OooO0O0  reason: collision with other inner class name */
                    /* loaded from: classes4.dex */
                    public static final class C2848OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
                        public C2848OooO0O0() {
                            super(0);
                        }

                        public final void OooO0O0() {
                            C2845OooO00o oooO00o = C2845OooO00o.this;
                            OpenScreenActivity openScreenActivity = OpenScreenActivity.this;
                            C1795qs[] qsVarArr = {C1976vs.OooO00o("Update", oooO00o.OooO0o)};
                            Intent intent = new Intent(openScreenActivity, ModuleActivity.class);
                            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                            openScreenActivity.startActivity(intent);
                            OpenScreenActivity.this.finish();
                        }

                        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
                        public /* bridge */ /* synthetic */ C2122zs invoke() {
                            OooO0O0();
                            return C2122zs.OooO00o;
                        }
                    }

                    public OooO0O0(AbstractC1476hu huVar) {
                        super(3, huVar);
                    }

                    @Override // com.google.android.exoplayer2.util.AbstractC1264bw
                    public final Object OooO00o(g20<? super Integer> g20Var, Throwable th, AbstractC1476hu<? super C2122zs> huVar) {
                        return ((OooO0O0) OooO0Oo(g20Var, th, huVar)).invokeSuspend(C2122zs.OooO00o);
                    }

                    public final AbstractC1476hu<C2122zs> OooO0Oo(g20<? super Integer> g20Var, Throwable th, AbstractC1476hu<? super C2122zs> huVar) {
                        C1907tw.OooO0o0(g20Var, "$this$create");
                        C1907tw.OooO0o0(huVar, "continuation");
                        return new OooO0O0(huVar);
                    }

                    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                    public final Object invokeSuspend(Object obj) {
                        C1726ou.OooO0OO();
                        if (this.OooO0Oo == 0) {
                            C1868ss.OooO0O0(obj);
                            for (InfoEntity.Token token : C2845OooO00o.this.OooO0o.getToken()) {
                                C1450h1.OooO0O0.OooO0o0(token.getApp(), token.getToken());
                            }
                            O0000000.OooO0O0.OooO0OO(OpenScreenActivity.this, new C2847OooO00o(), new C2848OooO0O0());
                            return C2122zs.OooO00o;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                /* renamed from: com.cxw.hv_launch.OpenScreenActivity$OooO00o$OooO00o$OooO00o$OooO0OO */
                /* loaded from: classes4.dex */
                public static final class OooO0OO implements g20<Integer> {
                    public OooO0OO() {
                    }

                    @Override // com.google.android.exoplayer2.util.g20
                    public Object OooO0OO(Integer num, AbstractC1476hu huVar) {
                        int intValue = num.intValue();
                        TextView textView = OpenScreenActivity.OooOO0O(OpenScreenActivity.this).OooO0OO;
                        C1907tw.OooO0Oo(textView, "binding.time");
                        C2090yw ywVar = C2090yw.OooO00o;
                        String format = String.format("%sS", Arrays.copyOf(new Object[]{C1797qu.OooO0O0(intValue)}, 1));
                        C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                        textView.setText(format);
                        return C2122zs.OooO00o;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C2845OooO00o(InfoEntity infoEntity, AbstractC1476hu huVar) {
                    super(2, huVar);
                    this.OooO0o = infoEntity;
                }

                @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
                    C1907tw.OooO0o0(huVar, "completion");
                    return new C2845OooO00o(this.OooO0o, huVar);
                }

                @Override // com.google.android.exoplayer2.util.AbstractC1227aw
                public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
                    return ((C2845OooO00o) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
                }

                @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                public final Object invokeSuspend(Object obj) {
                    Object OooO0OO2 = C1726ou.OooO0OO();
                    int i = this.OooO0Oo;
                    if (i == 0) {
                        C1868ss.OooO0O0(obj);
                        f20 OooO0O02 = h20.OooO0O0(h20.OooO0OO(h20.OooO00o(C1550jx.OooO0o(5, 0)), new C2846OooO00o(null)), new OooO0O0(null));
                        OooO0OO oooO0OO = new OooO0OO();
                        this.OooO0Oo = 1;
                        if (OooO0O02.OooO00o(oooO0OO, this) == OooO0OO2) {
                            return OooO0OO2;
                        }
                    } else if (i == 1) {
                        C1868ss.OooO0O0(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return C2122zs.OooO00o;
                }
            }

            public C2844OooO00o() {
                super(1);
            }

            public final void OooO0O0(InfoEntity infoEntity) {
                C1907tw.OooO0o0(infoEntity, WebvttCueParser.TAG_ITALIC);
                C2055xy.OooO0O0(OpenScreenActivity.this, null, null, new C2845OooO00o(infoEntity, null), 3, null);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(InfoEntity infoEntity) {
                OooO0O0(infoEntity);
                return C2122zs.OooO00o;
            }
        }

        /* loaded from: classes4.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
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

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<InfoEntity> v0Var) {
            OpenScreenActivity openScreenActivity = OpenScreenActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(openScreenActivity, v0Var, new C2844OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    public static final /* synthetic */ ActivityOpenScreenBinding OooOO0O(OpenScreenActivity openScreenActivity) {
        return openScreenActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooO0OO();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        O0000000.OooO0O0.OooO0O0(this);
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.OooOOo0(true);
        oo000o.Oooo00o();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.OooO0oO.getCoroutineContext();
    }
}

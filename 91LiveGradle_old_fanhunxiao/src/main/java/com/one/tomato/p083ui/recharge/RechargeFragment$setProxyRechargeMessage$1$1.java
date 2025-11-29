package com.one.tomato.p083ui.recharge;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.JCOrderRecord;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$setProxyRechargeMessage$1$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$setProxyRechargeMessage$1$1 implements Observer<JCOrderRecord> {
    final /* synthetic */ RechargeFragment $this_run;

    @Override // p114io.reactivex.Observer
    public void onComplete() {
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
    }

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        Intrinsics.checkParameterIsNotNull(disposable, "d");
    }

    RechargeFragment$setProxyRechargeMessage$1$1(RechargeFragment rechargeFragment) {
        this.$this_run = rechargeFragment;
    }

    public void onNext(JCOrderRecord jCOrderRecord) {
        Intrinsics.checkParameterIsNotNull(jCOrderRecord, "jcOrderRecord");
        ArrayList<JCOrderRecord.ListBean> arrayList = jCOrderRecord.data;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<JCOrderRecord.ListBean> it = jCOrderRecord.data.iterator();
            while (it.hasNext()) {
                if (it.next().status == 1) {
                    LinearLayout linearLayout = (LinearLayout) this.$this_run._$_findCachedViewById(R$id.liner_show_have_message_and_order);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "liner_show_have_message_and_order");
                    linearLayout.setVisibility(0);
                    TextView textView = (TextView) this.$this_run._$_findCachedViewById(R$id.text_have_message);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "text_have_message");
                    textView.setText(AppUtil.getString(R.string.agent_order_nodone));
                    return;
                }
            }
        }
    }
}

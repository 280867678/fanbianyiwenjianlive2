package defpackage;

import com.one.tomato.entity.AgentOrderList;
import com.one.tomato.entity.FeedbackOrderCheck;
import com.one.tomato.entity.RechargeOnlineUnCallback;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.mvp.base.view.a;
import java.util.ArrayList;

/* compiled from: IFeedbackOrderContact.kt */
/* renamed from: ik  reason: default package */
/* loaded from: classes.dex */
public interface ik extends a {
    void a(FeedbackOrderCheck feedbackOrderCheck, RechargeProblemOrder rechargeProblemOrder);

    void f(ArrayList<AgentOrderList.DataBean> arrayList);

    void h(ArrayList<RechargeOnlineUnCallback> arrayList);
}

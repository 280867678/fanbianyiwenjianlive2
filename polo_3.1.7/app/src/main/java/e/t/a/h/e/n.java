package e.t.a.h.e;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.f.g.g;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.List;

/* compiled from: AwardDetailPresenter.java */
/* loaded from: classes2.dex */
public class n extends e.t.a.e.a<g> {

    /* renamed from: e  reason: collision with root package name */
    public String f12555e;

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12556a;

        public a(String str) {
            this.f12556a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((g) n.this.e()).i(i2, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((g) n.this.e()).b(n.this.b(this.f12556a));
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<AwardDetailEntity> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(AwardDetailEntity awardDetailEntity) {
            ((g) n.this.e()).a(awardDetailEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((g) n.this.e()).d(i2, str);
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<HttpResultPageModel<MessageDetailEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12559b;

        public c(boolean z) {
            this.f12559b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null && !n.this.h()) {
                ((g) n.this.e()).b(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12559b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            n.this.a(bVar);
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements h<HttpResultPageModel<MessageDetailEntity>, p<HttpResultPageModel<MessageDetailEntity>>> {
        public d() {
        }

        /* renamed from: a */
        public p<HttpResultPageModel<MessageDetailEntity>> apply(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) throws Exception {
            return m.a(n.this.a(httpResultPageModel));
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<HttpResultPageModel<MessageDetailEntity>> {
        public e(n nVar) {
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12562a;

        public f(String str) {
            this.f12562a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((g) n.this.e()).f(i2, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((g) n.this.e()).a(n.this.a(this.f12562a));
        }
    }

    public n(Context context, g gVar) {
        super(context, gVar);
    }

    public void b(String str, ResultCallBack<Object> resultCallBack) {
        a(this.f11813a.getSaveGivenPrizeInfoService(new RequestParams().getAwardDetailParams(str)), new HttpRxObserver(c(), resultCallBack, true));
    }

    public void a(String str, String str2, String str3) {
        a(this.f11813a.addWinningMessage(new RequestParams().getAddMessageParams(str, str2, str3)), new HttpRxObserver(c(), new a(str2)));
    }

    public final MessageDetailEntity b(String str) {
        MessageDetailEntity messageDetailEntity = new MessageDetailEntity();
        messageDetailEntity.setSenderUserId(UserInfoManager.getInstance().getUserId());
        messageDetailEntity.setType(288);
        messageDetailEntity.setContent(str);
        messageDetailEntity.setSendTime(System.currentTimeMillis() / 1000);
        return messageDetailEntity;
    }

    public void a(StateView stateView, String str, boolean z) {
        a(this.f11813a.getAwardDetail(new RequestParams().getAwardDetailParams(str)), new HttpRxObserver(c(), new b(), stateView, z));
    }

    public void a(String str, int i2, boolean z) {
        this.f11813a.getMessageDetail(new RequestParams().getMessageDetailParams(str, i2)).c(new e(this)).a(new d()).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new c(z));
    }

    public void a(String str, String str2) {
        a(this.f11813a.addAddress(new RequestParams().getAddAddressParams(str, str2)), new HttpRxObserver(c(), new f(str2), true));
    }

    public void a(String str, ResultCallBack<AppealInfoEntity> resultCallBack) {
        a(this.f11813a.getAppealInfoService(new RequestParams().getAppealInfoParamsByAward(str)), new HttpRxObserver(c(), resultCallBack));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HttpResultPageModel<MessageDetailEntity> a(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) {
        HttpResultPageModel<MessageDetailEntity> httpResultPageModel2 = new HttpResultPageModel<>();
        httpResultPageModel2.pageNumber = httpResultPageModel.pageNumber;
        httpResultPageModel2.pageSize = httpResultPageModel.pageSize;
        httpResultPageModel2.totalRowsCount = httpResultPageModel.totalRowsCount;
        httpResultPageModel2.totalPageCount = httpResultPageModel.totalPageCount;
        List list = httpResultPageModel.dataList;
        a(list);
        httpResultPageModel2.dataList = list;
        return httpResultPageModel2;
    }

    public final List<MessageDetailEntity> a(List<MessageDetailEntity> list) {
        for (MessageDetailEntity messageDetailEntity : list) {
            if (TextUtils.equals(messageDetailEntity.getSenderUserId(), UserInfoManager.getInstance().getUserId())) {
                messageDetailEntity.setType(288);
            } else if (TextUtils.equals(messageDetailEntity.getReceiverUserId(), UserInfoManager.getInstance().getUserId())) {
                messageDetailEntity.setType(ConstantUtils.MSG_TYPE_OTHER);
            } else {
                messageDetailEntity.setType(ConstantUtils.MSG_TYPE_OTHER);
            }
            messageDetailEntity.setAvatar(this.f12555e);
        }
        return list;
    }

    public final MessageDetailEntity a(String str) {
        MessageDetailEntity messageDetailEntity = new MessageDetailEntity();
        messageDetailEntity.setSenderUserId(UserInfoManager.getInstance().getUserId());
        messageDetailEntity.setType(ConstantUtils.MSG_TYPE_ADDRESS);
        messageDetailEntity.setContent(str);
        messageDetailEntity.setSendTime(System.currentTimeMillis() / 1000);
        return messageDetailEntity;
    }

    public MessageDetailEntity a(String str, String str2, String str3, boolean z, boolean z2) {
        MessageDetailEntity messageDetailEntity = new MessageDetailEntity();
        messageDetailEntity.setSenderUserId(UserInfoManager.getInstance().getUserId());
        if (z2) {
            str = null;
        }
        messageDetailEntity.setReceiverUserId(str);
        messageDetailEntity.setType(ConstantUtils.MSG_TYPE_ADDRESS);
        messageDetailEntity.setContent(str2);
        messageDetailEntity.setSelected(z);
        messageDetailEntity.setSendTime(NumberUtils.string2long(str3));
        return messageDetailEntity;
    }
}

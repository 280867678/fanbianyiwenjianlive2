package p067e.slzhibo.library.ui.presenter;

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
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAwardDetailView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.n */
/* loaded from: classes2.dex */
public class AwardDetailPresenter extends BasePresenter<IAwardDetailView> {

    /* renamed from: e */
    public String f18347e;

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$a */
    /* loaded from: classes2.dex */
    public class C5404a implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18348a;

        public C5404a(String str) {
            this.f18348a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3122i(i, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3126b(AwardDetailPresenter.this.m3782b(this.f18348a));
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$b */
    /* loaded from: classes2.dex */
    public class C5405b implements ResultCallBack<AwardDetailEntity> {
        public C5405b() {
        }

        /* renamed from: a */
        public void onSuccess(AwardDetailEntity awardDetailEntity) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3128a(awardDetailEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3124d(i, str);
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$c */
    /* loaded from: classes2.dex */
    public class C5406c extends SimpleRxObserver<HttpResultPageModel<MessageDetailEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18351b;

        public C5406c(boolean z) {
            this.f18351b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null && !AwardDetailPresenter.this.m4427h()) {
                ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3125b(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18351b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            AwardDetailPresenter.this.m4434a(bVar);
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$d */
    /* loaded from: classes2.dex */
    public class C5407d implements Function<HttpResultPageModel<MessageDetailEntity>, ObservableSource<HttpResultPageModel<MessageDetailEntity>>> {
        public C5407d() {
        }

        /* renamed from: a */
        public ObservableSource<HttpResultPageModel<MessageDetailEntity>> apply(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) throws Exception {
            return Observable.m503a(AwardDetailPresenter.this.m3796a(httpResultPageModel));
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$e */
    /* loaded from: classes2.dex */
    public class C5408e extends ServerResultFunction<HttpResultPageModel<MessageDetailEntity>> {
        public C5408e(AwardDetailPresenter nVar) {
        }
    }

    /* compiled from: AwardDetailPresenter.java */
    /* renamed from: e.t.a.h.e.n$f */
    /* loaded from: classes2.dex */
    public class C5409f implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18354a;

        public C5409f(String str) {
            this.f18354a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3123f(i, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IAwardDetailView) AwardDetailPresenter.this.m4430e()).mo3127a(AwardDetailPresenter.this.m3791a(this.f18354a));
        }
    }

    public AwardDetailPresenter(Context context, IAwardDetailView gVar) {
        super(context, gVar);
    }

    /* renamed from: b */
    public void m3781b(String str, ResultCallBack<Object> resultCallBack) {
        m4435a(this.f17605a.getSaveGivenPrizeInfoService(new RequestParams().getAwardDetailParams(str)), new HttpRxObserver(m4432c(), resultCallBack, true));
    }

    /* renamed from: a */
    public void m3787a(String str, String str2, String str3) {
        m4435a(this.f17605a.addWinningMessage(new RequestParams().getAddMessageParams(str, str2, str3)), new HttpRxObserver(m4432c(), new C5404a(str2)));
    }

    /* renamed from: b */
    public final MessageDetailEntity m3782b(String str) {
        MessageDetailEntity messageDetailEntity = new MessageDetailEntity();
        messageDetailEntity.setSenderUserId(UserInfoManager.getInstance().getUserId());
        messageDetailEntity.setType(288);
        messageDetailEntity.setContent(str);
        messageDetailEntity.setSendTime(System.currentTimeMillis() / 1000);
        return messageDetailEntity;
    }

    /* renamed from: a */
    public void m3795a(StateView stateView, String str, boolean z) {
        m4435a(this.f17605a.getAwardDetail(new RequestParams().getAwardDetailParams(str)), new HttpRxObserver(m4432c(), new C5405b(), stateView, z));
    }

    /* renamed from: a */
    public void m3790a(String str, int i, boolean z) {
        this.f17605a.getMessageDetail(new RequestParams().getMessageDetailParams(str, i)).m484c(new C5408e(this)).m522a(new C5407d()).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5406c(z));
    }

    /* renamed from: a */
    public void m3788a(String str, String str2) {
        m4435a(this.f17605a.addAddress(new RequestParams().getAddAddressParams(str, str2)), new HttpRxObserver(m4432c(), new C5409f(str2), true));
    }

    /* renamed from: a */
    public void m3789a(String str, ResultCallBack<AppealInfoEntity> resultCallBack) {
        m4435a(this.f17605a.getAppealInfoService(new RequestParams().getAppealInfoParamsByAward(str)), new HttpRxObserver(m4432c(), resultCallBack));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final HttpResultPageModel<MessageDetailEntity> m3796a(HttpResultPageModel<MessageDetailEntity> httpResultPageModel) {
        HttpResultPageModel<MessageDetailEntity> httpResultPageModel2 = new HttpResultPageModel<>();
        httpResultPageModel2.pageNumber = httpResultPageModel.pageNumber;
        httpResultPageModel2.pageSize = httpResultPageModel.pageSize;
        httpResultPageModel2.totalRowsCount = httpResultPageModel.totalRowsCount;
        httpResultPageModel2.totalPageCount = httpResultPageModel.totalPageCount;
        List list = httpResultPageModel.dataList;
        m3785a(list);
        httpResultPageModel2.dataList = list;
        return httpResultPageModel2;
    }

    /* renamed from: a */
    public final List<MessageDetailEntity> m3785a(List<MessageDetailEntity> list) {
        for (MessageDetailEntity messageDetailEntity : list) {
            if (TextUtils.equals(messageDetailEntity.getSenderUserId(), UserInfoManager.getInstance().getUserId())) {
                messageDetailEntity.setType(288);
            } else if (TextUtils.equals(messageDetailEntity.getReceiverUserId(), UserInfoManager.getInstance().getUserId())) {
                messageDetailEntity.setType(ConstantUtils.MSG_TYPE_OTHER);
            } else {
                messageDetailEntity.setType(ConstantUtils.MSG_TYPE_OTHER);
            }
            messageDetailEntity.setAvatar(this.f18347e);
        }
        return list;
    }

    /* renamed from: a */
    public final MessageDetailEntity m3791a(String str) {
        MessageDetailEntity messageDetailEntity = new MessageDetailEntity();
        messageDetailEntity.setSenderUserId(UserInfoManager.getInstance().getUserId());
        messageDetailEntity.setType(ConstantUtils.MSG_TYPE_ADDRESS);
        messageDetailEntity.setContent(str);
        messageDetailEntity.setSendTime(System.currentTimeMillis() / 1000);
        return messageDetailEntity;
    }

    /* renamed from: a */
    public MessageDetailEntity m3786a(String str, String str2, String str3, boolean z, boolean z2) {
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

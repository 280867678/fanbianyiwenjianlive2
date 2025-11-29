package p067e.p304t.p305a.p316h.p317a.p320c;

import android.text.TextUtils;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.p018ui.activity.shelf.HJApplyOpenActivity;
import com.slzhibo.library.p018ui.activity.shelf.HJProductConfigActivity;

/* renamed from: e.t.a.h.a.c.x2 */
/* loaded from: classes2.dex */
public class MyLiveActivity implements ResultCallBack<HJShopEntity> {

    /* renamed from: a */
    public final /* synthetic */ com.slzhibo.library.p018ui.activity.mylive.MyLiveActivity f17973a;

    public MyLiveActivity(com.slzhibo.library.p018ui.activity.mylive.MyLiveActivity myLiveActivity) {
        this.f17973a = myLiveActivity;
    }

    /* renamed from: a */
    public void onSuccess(HJShopEntity hJShopEntity) {
        if (hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId) || TextUtils.isEmpty(hJShopEntity.shopId)) {
            this.f17973a.m17420g(false);
            this.f17973a.m18406b(HJApplyOpenActivity.class);
            return;
        }
        this.f17973a.m17420g(true);
        this.f17973a.m18406b(HJProductConfigActivity.class);
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i, String str) {
    }
}

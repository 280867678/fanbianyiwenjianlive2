package e.t.a.h.a.c;

import android.text.TextUtils;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity;

/* compiled from: MyLiveActivity.java */
/* loaded from: classes2.dex */
public class x2 implements ResultCallBack<HJShopEntity> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MyLiveActivity f12181a;

    public x2(MyLiveActivity myLiveActivity) {
        this.f12181a = myLiveActivity;
    }

    /* renamed from: a */
    public void onSuccess(HJShopEntity hJShopEntity) {
        if (hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId) || TextUtils.isEmpty(hJShopEntity.shopId)) {
            this.f12181a.g(false);
            this.f12181a.b(HJApplyOpenActivity.class);
            return;
        }
        this.f12181a.g(true);
        this.f12181a.b(HJProductConfigActivity.class);
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i2, String str) {
    }
}

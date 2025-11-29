package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p115ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.concurrent.TimeUnit;

/* renamed from: com.slzhibo.library.ui.adapter.UserAvatarListAdapter */
/* loaded from: classes6.dex */
public class UserAvatarListAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    private UserListClickListener listener;

    /* renamed from: com.slzhibo.library.ui.adapter.UserAvatarListAdapter$UserListClickListener */
    /* loaded from: classes6.dex */
    public interface UserListClickListener {
        void onUserClick(UserEntity userEntity);
    }

    public UserAvatarListAdapter(int i) {
        super(i);
    }

    public void removeItemById(String str) {
        try {
            for (T t : this.mData) {
                if (TextUtils.equals(str, t.getUserId())) {
                    this.mData.remove(t);
                    notifyDataSetChanged();
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, final UserEntity userEntity) {
        RxView.clicks(baseViewHolder.itemView).throttleFirst(500L, TimeUnit.MILLISECONDS).subscribe(new SimpleRxObserver<Object>() { // from class: com.slzhibo.library.ui.adapter.UserAvatarListAdapter.1
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (UserAvatarListAdapter.this.listener != null) {
                    UserAvatarListAdapter.this.listener.onUserClick(userEntity);
                }
            }
        });
        if (userEntity != null) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_user_avatar), userEntity.getAvatar());
            ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.fq_year_guard_icon);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_badge);
            int i = 0;
            imageView.setVisibility(userEntity.getGuardType() > NumberUtils.string2int("0") ? 0 : 4);
            imageView.setImageResource(userEntity.getGuardType() == NumberUtils.string2int("3") ? C6134R.C6138drawable.fq_ic_live_msg_year_guard : C6134R.C6138drawable.fq_ic_live_msg_mouth_guard);
            if (!AppUtils.isNobilityUser(userEntity.getNobilityType())) {
                i = 4;
            }
            imageView2.setVisibility(i);
            imageView2.setImageResource(getBadgeDrawableRes(userEntity.getNobilityType()));
        }
    }

    @DrawableRes
    private int getBadgeDrawableRes(int i) {
        switch (i) {
            case 1:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_1;
            case 2:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_2;
            case 3:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_3;
            case 4:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_4;
            case 5:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_5;
            case 6:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_6;
            case 7:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_7;
            default:
                return C6134R.C6138drawable.fq_ic_nobility_avatar_label_1;
        }
    }

    public void setOnItemClickListener(UserListClickListener userListClickListener) {
        this.listener = userListClickListener;
    }
}

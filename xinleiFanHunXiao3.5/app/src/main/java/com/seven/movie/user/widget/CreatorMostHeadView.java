package com.seven.movie.user.widget;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.user.C5753R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u000eH\u0002J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u001e\u001a\u00020\u000eH\u0002J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u000eH\u0002J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0012H\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006#"}, m104d2 = {"Lcom/seven/movie/user/widget/CreatorMostHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initView", "", "setData", "datas", "", "Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "rankType", "", "setSvipIcon", "ivUpVip", "Landroid/widget/ImageView;", "userType", "", "setTop1", "creatorRankInfop", "setTop1Empty", "setTop2", "setTop2Empty", "setTop3", "setTop3Empty", "startUpInfoActivity", "item", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreatorMostHeadView extends LinearLayout {
    private HashMap _$_findViewCache;
    @NotNull
    public View view;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatorMostHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ CreatorMostHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final View getView() {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        return view;
    }

    public final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_creator_header, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…reator_header,null,false)");
        this.view = inflate;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        view.setLayoutParams(layoutParams);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        addView(view2);
    }

    private final void setTop1(final CreatorRankInfop creatorRankInfop, String str) {
        HImageConfig hImageConfig = new HImageConfig(getContext());
        String avatarPath = creatorRankInfop != null ? creatorRankInfop.getAvatarPath() : null;
        if (avatarPath == null || avatarPath.length() == 0) {
            ((ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top1)).setImageResource(C5753R.mipmap.my_profile_nor);
        } else {
            ImageView imageView = (ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top1);
            String avatarPath2 = creatorRankInfop.getAvatarPath();
            if (avatarPath2 == null) {
                avatarPath2 = "";
            }
            hImageConfig.loadImg(imageView, avatarPath2, C5753R.C5757drawable.bg_avtar, true);
        }
        ImageView iv_top1_svip = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_top1_svip);
        Intrinsics.checkNotNullExpressionValue(iv_top1_svip, "iv_top1_svip");
        setSvipIcon(iv_top1_svip, creatorRankInfop.getUserType());
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top1_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.color_main));
        TextView tv_top1_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top1_name);
        Intrinsics.checkNotNullExpressionValue(tv_top1_name, "tv_top1_name");
        String nickname = creatorRankInfop.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        tv_top1_name.setText(nickname);
        TextView tv_top1_info = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top1_info);
        Intrinsics.checkNotNullExpressionValue(tv_top1_info, "tv_top1_info");
        tv_top1_info.setText(creatorRankInfop.getTypeName(str));
        ImageView iv_sign_1 = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_sign_1);
        Intrinsics.checkNotNullExpressionValue(iv_sign_1, "iv_sign_1");
        iv_sign_1.setVisibility(creatorRankInfop.getCreateFlag() ? getVisibility() : 8);
        ((RelativeLayout) _$_findCachedViewById(C5753R.C5758id.rl_top1)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.CreatorMostHeadView$setTop1$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CreatorMostHeadView.this.startUpInfoActivity(creatorRankInfop);
            }
        });
    }

    private final void setTop2(final CreatorRankInfop creatorRankInfop, String str) {
        HImageConfig hImageConfig = new HImageConfig(getContext());
        String avatarPath = creatorRankInfop != null ? creatorRankInfop.getAvatarPath() : null;
        if (avatarPath == null || avatarPath.length() == 0) {
            ((ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top2)).setImageResource(C5753R.mipmap.my_profile_nor);
        } else {
            ImageView imageView = (ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top2);
            String avatarPath2 = creatorRankInfop.getAvatarPath();
            if (avatarPath2 == null) {
                avatarPath2 = "";
            }
            hImageConfig.loadImg(imageView, avatarPath2, C5753R.C5757drawable.bg_avtar, true);
        }
        ImageView iv_top2_svip = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_top2_svip);
        Intrinsics.checkNotNullExpressionValue(iv_top2_svip, "iv_top2_svip");
        setSvipIcon(iv_top2_svip, creatorRankInfop.getUserType());
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top2_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.color_main));
        TextView tv_top2_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top2_name);
        Intrinsics.checkNotNullExpressionValue(tv_top2_name, "tv_top2_name");
        String nickname = creatorRankInfop.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        tv_top2_name.setText(nickname);
        TextView tv_top2_info = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top2_info);
        Intrinsics.checkNotNullExpressionValue(tv_top2_info, "tv_top2_info");
        tv_top2_info.setText(creatorRankInfop.getTypeName(str));
        ImageView iv_sign_2 = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_sign_2);
        Intrinsics.checkNotNullExpressionValue(iv_sign_2, "iv_sign_2");
        iv_sign_2.setVisibility(creatorRankInfop.getCreateFlag() ? getVisibility() : 8);
        ((RelativeLayout) _$_findCachedViewById(C5753R.C5758id.rl_top2)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.CreatorMostHeadView$setTop2$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CreatorMostHeadView.this.startUpInfoActivity(creatorRankInfop);
            }
        });
    }

    private final void setTop3(final CreatorRankInfop creatorRankInfop, String str) {
        HImageConfig hImageConfig = new HImageConfig(getContext());
        String avatarPath = creatorRankInfop != null ? creatorRankInfop.getAvatarPath() : null;
        if (avatarPath == null || avatarPath.length() == 0) {
            ((ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top3)).setImageResource(C5753R.mipmap.my_profile_nor);
        } else {
            ImageView imageView = (ImageView) _$_findCachedViewById(C5753R.C5758id.cv_top3);
            String avatarPath2 = creatorRankInfop.getAvatarPath();
            if (avatarPath2 == null) {
                avatarPath2 = "";
            }
            hImageConfig.loadImg(imageView, avatarPath2, C5753R.C5757drawable.bg_avtar, true);
        }
        ImageView iv_top3_svip = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_top3_svip);
        Intrinsics.checkNotNullExpressionValue(iv_top3_svip, "iv_top3_svip");
        setSvipIcon(iv_top3_svip, creatorRankInfop.getUserType());
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top3_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.color_main));
        TextView tv_top3_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top3_name);
        Intrinsics.checkNotNullExpressionValue(tv_top3_name, "tv_top3_name");
        String nickname = creatorRankInfop.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        tv_top3_name.setText(nickname);
        TextView tv_top3_info = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top3_info);
        Intrinsics.checkNotNullExpressionValue(tv_top3_info, "tv_top3_info");
        tv_top3_info.setText(creatorRankInfop.getTypeName(str));
        ImageView iv_sign_3 = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_sign_3);
        Intrinsics.checkNotNullExpressionValue(iv_sign_3, "iv_sign_3");
        iv_sign_3.setVisibility(creatorRankInfop.getCreateFlag() ? getVisibility() : 8);
        ((RelativeLayout) _$_findCachedViewById(C5753R.C5758id.rl_top3)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.widget.CreatorMostHeadView$setTop3$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CreatorMostHeadView.this.startUpInfoActivity(creatorRankInfop);
            }
        });
    }

    private final void setTop1Empty() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top1_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.text_99));
        TextView tv_top1_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top1_name);
        Intrinsics.checkNotNullExpressionValue(tv_top1_name, "tv_top1_name");
        tv_top1_name.setText("暂无");
    }

    private final void setTop2Empty() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top2_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.text_99));
        TextView tv_top2_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top2_name);
        Intrinsics.checkNotNullExpressionValue(tv_top2_name, "tv_top2_name");
        tv_top2_name.setText("暂无");
    }

    private final void setTop3Empty() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_top3_name)).setTextColor(ContextCompat.getColor(getContext(), C5753R.C5756color.text_99));
        TextView tv_top3_name = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_top3_name);
        Intrinsics.checkNotNullExpressionValue(tv_top3_name, "tv_top3_name");
        tv_top3_name.setText("暂无");
    }

    public final void setData(@NotNull List<CreatorRankInfop> datas, @NotNull String rankType) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        view.setVisibility(datas.isEmpty() ^ true ? 0 : 8);
        if ((!datas.isEmpty()) && datas.size() >= 3) {
            setTop1(datas.get(0), rankType);
            setTop2(datas.get(1), rankType);
            setTop3(datas.get(2), rankType);
        } else if ((!datas.isEmpty()) && datas.size() == 2) {
            setTop1(datas.get(0), rankType);
            setTop2(datas.get(1), rankType);
            setTop3Empty();
        } else if ((!datas.isEmpty()) && datas.size() == 1) {
            setTop1(datas.get(0), rankType);
            setTop2Empty();
            setTop3Empty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startUpInfoActivity(CreatorRankInfop creatorRankInfop) {
        Bundle bundle = new Bundle();
        String str = null;
        String avatarPath = creatorRankInfop != null ? creatorRankInfop.getAvatarPath() : null;
        Integer valueOf = creatorRankInfop != null ? Integer.valueOf(creatorRankInfop.getUserId()) : null;
        Intrinsics.checkNotNull(valueOf);
        int intValue = valueOf.intValue();
        if (creatorRankInfop != null) {
            str = creatorRankInfop.getNickname();
        }
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarPath, intValue, str));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    private final void setSvipIcon(ImageView imageView, int i) {
        if (i == 0) {
            imageView.setVisibility(4);
        } else if (i == 1) {
            imageView.setVisibility(0);
            imageView.setImageResource(C5753R.mipmap.common_tag_vip);
        } else if (i == 2) {
            imageView.setVisibility(0);
            imageView.setImageResource(C5753R.mipmap.common_tag_svip);
        } else if (i == 3) {
            imageView.setVisibility(0);
            imageView.setImageResource(C5753R.mipmap.common_tag_ssvip);
        }
    }
}

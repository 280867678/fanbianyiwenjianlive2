package com.one.cucumber.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.p036a.AbstractC1058c;
import cc.shinichi.library.view.p036a.AbstractC1059d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.UploadBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.UploadEditEvent;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.VideoTagView;
import com.previewlibrary.GPreviewActivity;
import com.previewlibrary.enitity.ImageViewInfo;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class UploadAdapter extends BaseUpMultiItemQuickAdapter<UploadBean, BaseViewHolder> {

    /* renamed from: a */
    public static final Map<Integer, Integer> f28406a = new HashMap();

    /* renamed from: b */
    private Activity f28407b;

    /* renamed from: com.one.cucumber.adapter.UploadAdapter$b */
    /* loaded from: classes4.dex */
    public static class C8755b {

        /* renamed from: a */
        public static final int f28416a = 1001;

        /* renamed from: b */
        public static final int f28417b = 1002;

        /* renamed from: c */
        public static final int f28418c = 1003;

        /* renamed from: d */
        public static final int f28419d = 1004;

        /* renamed from: e */
        public static final int f28420e = 1005;

        /* renamed from: f */
        public static final int f28421f = 1006;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m41719a(Activity activity, View view, int i) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m41709b(Activity activity, View view, int i) {
    }

    static {
        f28406a.put(1001, Integer.valueOf(C8607R.C8611layout.item_my_video));
        f28406a.put(1002, Integer.valueOf(C8607R.C8611layout.item_short_video));
        f28406a.put(1003, Integer.valueOf(C8607R.C8611layout.item_my_video));
        f28406a.put(1004, Integer.valueOf(C8607R.C8611layout.item_my_video));
        f28406a.put(1005, Integer.valueOf(C8607R.C8611layout.item_picture));
        f28406a.put(1006, Integer.valueOf(C8607R.C8611layout.item_article));
    }

    public UploadAdapter(Activity activity) {
        super(new ArrayList());
        this.f28407b = activity;
        for (Integer num : f28406a.keySet()) {
            int intValue = num.intValue();
            addItemType(intValue, f28406a.get(Integer.valueOf(intValue)).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, UploadBean uploadBean) {
        switch (uploadBean.getItemType()) {
            case 1001:
            case 1003:
            case 1004:
                m41698e(baseViewHolder, uploadBean);
                return;
            case 1002:
                m41700d(baseViewHolder, uploadBean);
                return;
            case 1005:
                m41703c(baseViewHolder, uploadBean);
                return;
            case 1006:
                m41707b(baseViewHolder, uploadBean);
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    private void m41707b(final BaseViewHolder baseViewHolder, final UploadBean uploadBean) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), l.getIcon());
        if (!TextUtils.isEmpty(l.getAliasName())) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, l.getAliasName());
        } else if (!TextUtils.isEmpty(l.getName())) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, l.getName());
        } else {
            baseViewHolder.setText(C8607R.C8610id.tv_name, C10724x.m35991b(l.getPhone()));
        }
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.badge_view)).m35139a(uploadBean);
        baseViewHolder.setText(C8607R.C8610id.tv_time, uploadBean.getGmtCreate());
        baseViewHolder.setText(C8607R.C8610id.tv_title, uploadBean.getMovName());
        baseViewHolder.setText(C8607R.C8610id.tv_content, Html.fromHtml(uploadBean.getContent()));
        baseViewHolder.setGone(C8607R.C8610id.cb_check, uploadBean.isShowCheck()).setChecked(C8607R.C8610id.cb_check, uploadBean.isCheck());
        int i = C8607R.C8610id.tv_comment;
        baseViewHolder.setText(i, uploadBean.getCommentCnt() + "");
        int i2 = C8607R.C8610id.tv_like;
        baseViewHolder.setText(i2, uploadBean.getFavorCnt() + "");
        baseViewHolder.setGone(C8607R.C8610id.tv_talk, TextUtils.isEmpty(uploadBean.getTopicName()) ^ true);
        int i3 = C8607R.C8610id.tv_talk;
        baseViewHolder.setText(i3, "#" + uploadBean.getTopicName());
        int state = uploadBean.getState();
        if (state == -1) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_check, C8607R.string.video_audit_fail_del);
        } else if (state == 1) {
            baseViewHolder.setText(C8607R.C8610id.tv_check, "");
        } else if (state != 2) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.save_success)).setText(C8607R.C8610id.tv_check, C8607R.string.video_auditing);
        } else {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_check, C8607R.string.video_audit_fail);
        }
        baseViewHolder.setOnCheckedChangeListener(C8607R.C8610id.cb_check, new CompoundButton.OnCheckedChangeListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$We6Phbe-LhTfBGKSUIoNZt_oTSs
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                UploadAdapter.this.m41701d(baseViewHolder, compoundButton, z);
            }
        });
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$qrRwn1iRw_XYxDAcl6sgI91kXcs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadAdapter.this.m41699d(uploadBean, view);
            }
        });
        baseViewHolder.getView(C8607R.C8610id.tv_talk).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$h7cTb7zHNBfYst4XCGrlYCgnQ_c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadAdapter.this.m41702c(uploadBean, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m41701d(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        List<T> data = getData();
        if (data.size() > 0 && data.size() > baseViewHolder.getAdapterPosition()) {
            ((UploadBean) data.get(baseViewHolder.getAdapterPosition())).setCheck(z);
            EventBus.getDefault().post(UploadEditEvent.newInstance(2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m41699d(UploadBean uploadBean, View view) {
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30156e, "", uploadBean.getId() + uploadBean.getMovName());
        int state = uploadBean.getState();
        if (state == -1) {
            C10650ay.m36472a(C8607R.string.video_audit_fail_del);
        } else if (state != 1) {
            if (state != 2) {
                C10650ay.m36472a(C8607R.string.video_auditing);
            } else {
                C10650ay.m36472a(C8607R.string.video_audit_fail);
            }
        } else if (uploadBean.getUpState() == 1 || uploadBean.getState() == -1) {
            CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 10, m41712a(uploadBean));
        } else {
            C10650ay.m36467a("暂未上架，请耐心等待！");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m41702c(UploadBean uploadBean, View view) {
        TopicDetailsActivity.m37940a(this.f28407b, uploadBean.getTopicId());
    }

    /* renamed from: c */
    private void m41703c(final BaseViewHolder baseViewHolder, UploadBean uploadBean) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), l.getIcon());
        if (!TextUtils.isEmpty(l.getAliasName())) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, l.getAliasName());
        } else if (!TextUtils.isEmpty(l.getName())) {
            baseViewHolder.setText(C8607R.C8610id.tv_name, l.getName());
        } else {
            baseViewHolder.setText(C8607R.C8610id.tv_name, C10724x.m35991b(l.getPhone()));
        }
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.badge_view)).m35139a(uploadBean);
        baseViewHolder.setText(C8607R.C8610id.tv_time, uploadBean.getGmtCreate());
        baseViewHolder.setGone(C8607R.C8610id.tv_desc, !TextUtils.isEmpty(uploadBean.getMovDesc()));
        baseViewHolder.setText(C8607R.C8610id.tv_desc, uploadBean.getMovDesc());
        baseViewHolder.setGone(C8607R.C8610id.cb_check, uploadBean.isShowCheck()).setChecked(C8607R.C8610id.cb_check, uploadBean.isCheck());
        int i = C8607R.C8610id.tv_comment;
        baseViewHolder.setText(i, uploadBean.getCommentCnt() + "");
        int i2 = C8607R.C8610id.tv_like;
        baseViewHolder.setText(i2, uploadBean.getFavorCnt() + "");
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_check);
        int state = uploadBean.getState();
        if (state == -1) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_check, C8607R.string.video_audit_fail_del);
        } else if (state == 1) {
            baseViewHolder.setText(C8607R.C8610id.tv_check, "");
        } else if (state != 2) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.save_success)).setText(C8607R.C8610id.tv_check, C8607R.string.video_auditing);
        } else {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_check, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_check, C8607R.string.video_audit_fail);
        }
        UploadBean.AllCoversBean allCovers = uploadBean.getAllCovers();
        final ArrayList arrayList = new ArrayList();
        if (allCovers != null) {
            String horizontal_large = allCovers.getHorizontal_large();
            String vertical_large = allCovers.getVertical_large();
            if (!TextUtils.isEmpty(horizontal_large)) {
                vertical_large = horizontal_large;
            }
            if (TextUtils.isEmpty(vertical_large)) {
                baseViewHolder.setGone(C8607R.C8610id.iv_pic, false);
                baseViewHolder.setGone(C8607R.C8610id.recycle_view, false);
            } else {
                String[] split = vertical_large.split(C16737c.f52602r);
                if (split.length == 1) {
                    arrayList.add(split[0]);
                    baseViewHolder.setGone(C8607R.C8610id.iv_pic, true);
                    baseViewHolder.setGone(C8607R.C8610id.recycle_view, false);
                    C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_pic), split[0]);
                    baseViewHolder.getView(C8607R.C8610id.iv_pic).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.UploadAdapter.1
                        @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                        public void onSafeClick(View view) {
                            UploadAdapter.this.m41718a(view.getContext(), arrayList, 0);
                        }
                    });
                } else if (split.length > 1) {
                    arrayList.addAll(Arrays.asList(split));
                    baseViewHolder.setGone(C8607R.C8610id.iv_pic, false);
                    baseViewHolder.setGone(C8607R.C8610id.recycle_view, true);
                    RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.recycle_view);
                    recyclerView.setLayoutManager(new GridLayoutManager(this.f28407b, 3));
                    C8754a aVar = new C8754a(this.f28407b, C8607R.C8611layout.item_pic, split);
                    aVar.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.adapter.UploadAdapter.2
                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                            UploadAdapter.this.m41718a(view.getContext(), arrayList, i3);
                        }
                    });
                    recyclerView.setAdapter(aVar);
                    if (recyclerView.getItemDecorationCount() < 1) {
                        recyclerView.addItemDecoration(new GridItemDecoration.C10933a(this.f28407b).m35328d(C8607R.dimen.dimen_5).m35329c(C8607R.dimen.dimen_5).m35333a(C8607R.color.layer_background).m35332a(true).m35335a());
                    }
                } else {
                    baseViewHolder.setGone(C8607R.C8610id.iv_pic, false);
                    baseViewHolder.setGone(C8607R.C8610id.recycle_view, false);
                }
            }
        }
        baseViewHolder.setOnCheckedChangeListener(C8607R.C8610id.cb_check, new CompoundButton.OnCheckedChangeListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$tfd6PzXIQXr_nLCNPfibPZClu98
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                UploadAdapter.this.m41704c(baseViewHolder, compoundButton, z);
            }
        });
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.UploadAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UploadBean uploadBean2 = (UploadBean) UploadAdapter.this.mData.get(baseViewHolder.getAdapterPosition());
                C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30156e, "", uploadBean2.getId() + uploadBean2.getMovName());
                int state2 = uploadBean2.getState();
                if (state2 == -1) {
                    C10650ay.m36472a(C8607R.string.video_audit_fail_del);
                } else if (state2 != 1) {
                    if (state2 != 2) {
                        C10650ay.m36472a(C8607R.string.video_auditing);
                    } else {
                        C10650ay.m36472a(C8607R.string.video_audit_fail);
                    }
                } else if (uploadBean2.getUpState() == 1 || uploadBean2.getState() == -1) {
                    CommunityDetailActivity.m37706a(UploadAdapter.this.f28407b, uploadBean2.getSquareId(), 3, UploadAdapter.this.m41712a(uploadBean2));
                } else {
                    C10650ay.m36467a("暂未上架，请耐心等待！");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m41704c(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        List<T> data = getData();
        if (data.size() > 0 && data.size() > baseViewHolder.getAdapterPosition()) {
            ((UploadBean) data.get(baseViewHolder.getAdapterPosition())).setCheck(z);
            EventBus.getDefault().post(UploadEditEvent.newInstance(2));
        }
    }

    /* renamed from: d */
    private void m41700d(final BaseViewHolder baseViewHolder, final UploadBean uploadBean) {
        baseViewHolder.setGone(C8607R.C8610id.cb_check, uploadBean.isShowCheck()).setChecked(C8607R.C8610id.cb_check, uploadBean.isCheck());
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34957a(uploadBean);
        }
        TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_desc);
        int state = uploadBean.getState();
        if (state == -1) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_audit_fail_del);
        } else if (state == 1) {
            BaseViewHolder textColor = baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.dd_desc));
            int i = C8607R.C8610id.tv_desc;
            textColor.setText(i, uploadBean.getFavorCnt() + "");
            Drawable drawable = this.f28407b.getResources().getDrawable(C8607R.C8609drawable.like_short);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(drawable, null, null, null);
        } else if (state != 2) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.pic_text)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_auditing);
        } else {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_audit_fail);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
        String horizontal_large = uploadBean.getAllCovers().getHorizontal_large();
        horizontal_large = uploadBean.getAllCovers().getVertical_large();
        if (TextUtils.isEmpty(horizontal_large)) {
        }
        C8930b.m41333c(imageView, horizontal_large);
        baseViewHolder.setOnCheckedChangeListener(C8607R.C8610id.cb_check, new CompoundButton.OnCheckedChangeListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$i9SpeFBUKfJDdHx3RpBRO7y6xdM
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                UploadAdapter.this.m41708b(baseViewHolder, compoundButton, z);
            }
        });
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$eDTWvo0kM23ecL_jRNgkKDUpFX0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadAdapter.this.m41705b(uploadBean, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41708b(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        List<T> data = getData();
        if (data.size() > 0 && data.size() > baseViewHolder.getAdapterPosition()) {
            ((UploadBean) data.get(baseViewHolder.getAdapterPosition())).setCheck(z);
            EventBus.getDefault().post(UploadEditEvent.newInstance(2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m41705b(UploadBean uploadBean, View view) {
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30156e, "", uploadBean.getId() + uploadBean.getMovName());
        int state = uploadBean.getState();
        if (state == -1) {
            C10650ay.m36472a(C8607R.string.video_audit_fail_del);
        } else if (state != 1) {
            if (state != 2) {
                C10650ay.m36472a(C8607R.string.video_auditing);
            } else {
                C10650ay.m36472a(C8607R.string.video_audit_fail);
            }
        } else if (uploadBean.getUpState() != 1 && uploadBean.getState() != -1) {
            C10650ay.m36467a("暂未上架，请耐心等待！");
        } else if (uploadBean.getResourceType() == 3) {
            ArrayList arrayList = new ArrayList();
            MyVideoBean myVideoBean = new MyVideoBean();
            myVideoBean.setUploadIcon(uploadBean.getIcon());
            myVideoBean.setUploadInviteCode(C10633an.m36595a().m36558l().getMyInviteCode());
            myVideoBean.setUploadName(uploadBean.getName());
            myVideoBean.setState(0);
            myVideoBean.setAddress(uploadBean.getAddress());
            myVideoBean.setMovName(uploadBean.getMovName());
            myVideoBean.setCover(uploadBean.getCover());
            myVideoBean.setFavorCnt(uploadBean.getFavorCnt());
            myVideoBean.setCommentCnt(uploadBean.getCommentCnt());
            myVideoBean.setHasFavor(true);
            myVideoBean.setMovDesc(uploadBean.getMovDesc());
            myVideoBean.setMovId(uploadBean.getMovId());
            myVideoBean.setTag(uploadBean.getTag());
            arrayList.add(myVideoBean);
            ShortVideoSecondLevelActivity.m37396a(this.f28407b, C10633an.m36595a().m36558l().getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
        }
    }

    /* renamed from: e */
    private void m41698e(final BaseViewHolder baseViewHolder, final UploadBean uploadBean) {
        baseViewHolder.setText(C8607R.C8610id.tv_time, uploadBean.getMins()).setText(C8607R.C8610id.tv_mov_name, TextUtils.isEmpty(uploadBean.getMovName()) ? uploadBean.getMovDesc() : uploadBean.getMovName()).setText(C8607R.C8610id.mov_num, uploadBean.getMovSnOri()).setGone(C8607R.C8610id.cb_check, uploadBean.isShowCheck()).setChecked(C8607R.C8610id.cb_check, uploadBean.isCheck()).setVisible(C8607R.C8610id.tv_gif, uploadBean.getResourceType() == 2).setVisible(C8607R.C8610id.tv_time, uploadBean.getResourceType() == 1 || uploadBean.getResourceType() == 5);
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34957a(uploadBean);
        }
        if (uploadBean.getResourceType() == 1 || uploadBean.getResourceType() == 5) {
            baseViewHolder.setVisible(C8607R.C8610id.tv_gif, false);
        } else if (uploadBean.getResourceType() == 2 || uploadBean.getResourceType() == 4) {
            baseViewHolder.setVisible(C8607R.C8610id.tv_gif, true);
            baseViewHolder.setText(C8607R.C8610id.tv_gif, "GIF");
        } else if (uploadBean.getResourceType() == 3) {
            baseViewHolder.setVisible(C8607R.C8610id.tv_gif, true);
            baseViewHolder.setText(C8607R.C8610id.tv_gif, C8607R.string.tab_douyin);
        }
        int state = uploadBean.getState();
        if (state == -1) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_audit_fail_del);
        } else if (state == 0) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.title)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_auditing);
        } else if (state == 1) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.title)).setText(C8607R.C8610id.tv_desc, uploadBean.getPlayCntStr());
        } else if (state == 2) {
            baseViewHolder.setTextColor(C8607R.C8610id.tv_desc, this.f28407b.getResources().getColor(C8607R.color.remind)).setText(C8607R.C8610id.tv_desc, C8607R.string.video_audit_fail);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover);
        if (uploadBean.getAllCovers() != null) {
            String horizontal_large = uploadBean.getAllCovers().getHorizontal_large();
            horizontal_large = uploadBean.getAllCovers().getVertical_large();
            if (TextUtils.isEmpty(horizontal_large)) {
            }
            C8930b.m41333c(imageView, horizontal_large);
        }
        baseViewHolder.setOnCheckedChangeListener(C8607R.C8610id.cb_check, new CompoundButton.OnCheckedChangeListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$FKWBlgsjwdXJQMSGayKXlP8yt9s
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                UploadAdapter.this.m41717a(baseViewHolder, compoundButton, z);
            }
        });
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$aXPuSFhBBGWGA8KdAErWHqIu97k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadAdapter.this.m41711a(uploadBean, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41717a(BaseViewHolder baseViewHolder, CompoundButton compoundButton, boolean z) {
        List<T> data = getData();
        if (data.size() > 0 && data.size() > baseViewHolder.getAdapterPosition()) {
            ((UploadBean) data.get(baseViewHolder.getAdapterPosition())).setCheck(z);
            EventBus.getDefault().post(UploadEditEvent.newInstance(2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41711a(UploadBean uploadBean, View view) {
        C8932e.m41311a("我的", C9025c.C9102z.C9112j.f30152a, C9025c.C9102z.C9112j.f30156e, "", uploadBean.getId() + uploadBean.getMovName());
        int state = uploadBean.getState();
        if (state == -1) {
            C10650ay.m36472a(C8607R.string.video_audit_fail_del);
        } else if (state == 0) {
            C10650ay.m36472a(C8607R.string.video_auditing);
        } else if (state != 1) {
            if (state != 2) {
                C10650ay.m36472a(C8607R.string.video_auditing);
            } else {
                C10650ay.m36472a(C8607R.string.video_audit_fail);
            }
        } else if (uploadBean.getUpState() != 1 && uploadBean.getState() != -1) {
            C10650ay.m36467a("暂未上架，请耐心等待！");
        } else if (uploadBean.getItemType() == 1001) {
            VideoPlayActivity.m37182a(this.f28407b, uploadBean.getMovId());
        } else if (uploadBean.getItemType() == 1002) {
            ArrayList arrayList = new ArrayList();
            MyVideoBean myVideoBean = new MyVideoBean();
            myVideoBean.setUploadIcon(uploadBean.getIcon());
            myVideoBean.setUploadInviteCode(C10633an.m36595a().m36558l().getMyInviteCode());
            myVideoBean.setUploadName(uploadBean.getName());
            myVideoBean.setState(0);
            myVideoBean.setAddress(uploadBean.getAddress());
            myVideoBean.setMovName(uploadBean.getMovName());
            myVideoBean.setCover(uploadBean.getCover());
            myVideoBean.setFavorCnt(uploadBean.getFavorCnt());
            myVideoBean.setCommentCnt(uploadBean.getCommentCnt());
            myVideoBean.setHasFavor(true);
            myVideoBean.setMovDesc(uploadBean.getMovDesc());
            myVideoBean.setMovId(uploadBean.getMovId());
            myVideoBean.setTag(uploadBean.getTag());
            arrayList.add(myVideoBean);
            ShortVideoSecondLevelActivity.m37396a(this.f28407b, C10633an.m36595a().m36558l().getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
        } else if (uploadBean.getItemType() == 1003) {
            CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 2, m41712a(uploadBean));
        } else if (uploadBean.getItemType() == 1004) {
            if (uploadBean.getResourceType() == 4) {
                CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 4, m41712a(uploadBean));
            } else if (uploadBean.getResourceType() == 5) {
                CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 5, m41712a(uploadBean));
            }
        } else if (uploadBean.getItemType() == 1005) {
            CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 3, m41712a(uploadBean));
        } else if (uploadBean.getItemType() == 1006) {
            CommunityDetailActivity.m37706a(this.f28407b, uploadBean.getSquareId(), 10, m41712a(uploadBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<String> m41712a(UploadBean uploadBean) {
        UploadBean.AllCoversBean allCovers;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!(uploadBean == null || (allCovers = uploadBean.getAllCovers()) == null)) {
            String horizontal_large = allCovers.getHorizontal_large();
            String vertical_large = allCovers.getVertical_large();
            if (!TextUtils.isEmpty(horizontal_large)) {
                vertical_large = horizontal_large;
            }
            if (TextUtils.isEmpty(vertical_large)) {
                return arrayList;
            }
            String[] split = vertical_large.split(C16737c.f52602r);
            if (split.length == 1) {
                arrayList.add(split[0]);
            } else if (split.length > 1) {
                arrayList.addAll(Arrays.asList(split));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m41710a(boolean z) {
        List<T> data = getData();
        for (int i = 0; i < data.size(); i++) {
            ((UploadBean) data.get(i)).setCheck(z);
        }
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public int m41720a() {
        List<T> data = getData();
        int i = 0;
        for (int i2 = 0; i2 < data.size(); i2++) {
            if (((UploadBean) data.get(i2)).isCheck()) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.adapter.UploadAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8754a extends BaseQuickAdapter<String, BaseViewHolder> {
        public C8754a(final Context context, int i, String[] strArr) {
            super(i);
            setNewData(new ArrayList(Arrays.asList(strArr)));
            final ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                arrayList.add(new ImageViewInfo(str));
            }
            setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$UploadAdapter$a$0qFfOP7xtc0YsPHOub9PLLtKF3w
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    GPreviewActivity.m34042a(context, arrayList, i2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @SuppressLint({"ClickableViewAccessibility"})
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, String str) {
            C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_pic), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41718a(Context context, List<String> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ImageInfo imageInfo = new ImageInfo();
            String c = C10700h.m36195a().m36183c(list.get(i2));
            imageInfo.setThumbnailUrl(C10680c.m36272p(c + list.get(i2)));
            imageInfo.setOriginUrl(C10680c.m36272p(c + list.get(i2)));
            arrayList.add(imageInfo);
        }
        ImagePreview.m70337a().m70333a(context).m70336a(i).m70326a(arrayList).m70332a(ImagePreview.LoadStrategy.Default).m70322b(C10723w.f36409h).m70315d(300).m70305g(false).m70308f(true).m70314d(true).m70311e(true).m70320b(true).m70309f(C8607R.C8609drawable.ic_action_close).m70325a(false).m70306g(C8607R.C8609drawable.icon_download_new).m70302h(true).m70312e(C8607R.C8609drawable.shape_indicator_bg).m70303h(C8607R.C8609drawable.load_failed).m70331a($$Lambda$UploadAdapter$Hq_3OEjbTjPOZMO_LQffVQZtXo.INSTANCE).m70330a($$Lambda$UploadAdapter$xmOSzDYjQMqZqo5RKBN6dWl1V_w.INSTANCE).m70329a(new AbstractC1058c() { // from class: com.one.cucumber.adapter.UploadAdapter.5
            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: a */
            public void mo38014a(int i3) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: a */
            public void mo38013a(int i3, float f, int i4) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: b */
            public void mo38012b(int i3) {
            }
        }).m70334a(ImagePreview.f3002a, new AbstractC1059d() { // from class: com.one.cucumber.adapter.UploadAdapter.4
            @Override // cc.shinichi.library.view.p036a.AbstractC1059d
            /* renamed from: a */
            public void mo38016a(View view) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1059d
            /* renamed from: a */
            public void mo38015a(View view, int i3) {
                ((ProgressBar) view.findViewById(C8607R.C8610id.sh_progress_view)).setProgress(i3);
                ((TextView) view.findViewById(C8607R.C8610id.sh_progress_text)).setText(i3 + "%");
            }
        }).m70338A();
    }
}

package com.one.tomato.mvp.ui.topic.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.luck.picture.lib.PictureSelectionModel;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.dialog.PublishTipDialog;
import com.one.tomato.entity.PublishInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter;
import com.one.tomato.thirdpart.pictureselector.SelectPicTypeUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.ToastUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: TopicPublishActivity.kt */
/* loaded from: classes3.dex */
public final class TopicPublishActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private PublishInfo imagePublishInfo;
    private int publishType;
    private PublishInfo readPublishInfo;
    private SelectGridImageAdapter selectGridImageAdapter;
    private SelectPicTypeUtil selectPicTypeUtil;
    private PublishInfo videoPublishInfo;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_topic_publish;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: TopicPublishActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Activity context, PublishInfo publishInfo) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, TopicPublishActivity.class);
            intent.putExtra("publishInfo", publishInfo);
            context.startActivityForResult(intent, 100);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initGridImgAdapter();
        addOnClick();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        PublishInfo publishInfo = (PublishInfo) getIntent().getParcelableExtra("publishInfo");
        if (publishInfo != null) {
            this.publishType = publishInfo.getPostType();
            int i = this.publishType;
            if (i == 1) {
                this.imagePublishInfo = publishInfo;
            } else if (i == 2) {
                this.videoPublishInfo = publishInfo;
            } else if (i == 3) {
                this.readPublishInfo = publishInfo;
            }
            ((RelativeLayout) _$_findCachedViewById(R$id.relate_check_agree)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$initData$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicPublishActivity.this.updateCheckTip();
                }
            });
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_add_media);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(TopicPublishActivity$initData$2.INSTANCE);
            }
            initPublishView();
        }
        updateCheckTip();
    }

    private final void addOnClick() {
        SelectGridImageAdapter selectGridImageAdapter = this.selectGridImageAdapter;
        if (selectGridImageAdapter != null) {
            selectGridImageAdapter.setOnItemClickListener(new SelectGridImageAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$addOnClick$1
                @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnItemClickListener
                public final void onItemClick(int i, View view) {
                    PublishInfo publishInfo;
                    PublishInfo publishInfo2;
                    PublishInfo publishInfo3;
                    publishInfo = TopicPublishActivity.this.getPublishInfo();
                    if (publishInfo == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (publishInfo.getSelectList().size() > 0) {
                        publishInfo2 = TopicPublishActivity.this.getPublishInfo();
                        if (publishInfo2 != null) {
                            LocalMedia media = publishInfo2.getSelectList().get(i);
                            Intrinsics.checkExpressionValueIsNotNull(media, "media");
                            int pictureToVideo = PictureMimeType.pictureToVideo(media.getPictureType());
                            if (pictureToVideo == 1) {
                                PictureSelectionModel themeStyle = PictureSelector.create(TopicPublishActivity.this).themeStyle(2131821198);
                                publishInfo3 = TopicPublishActivity.this.getPublishInfo();
                                if (publishInfo3 != null) {
                                    themeStyle.openExternalPreview(i, publishInfo3.getSelectList());
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            } else if (pictureToVideo == 2) {
                                PictureSelector.create(TopicPublishActivity.this).externalPictureVideo(media.getPath());
                            }
                        } else {
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                }
            });
        }
        SelectGridImageAdapter selectGridImageAdapter2 = this.selectGridImageAdapter;
        if (selectGridImageAdapter2 != null) {
            selectGridImageAdapter2.setOnItemChangeListener(new SelectGridImageAdapter.OnItemChangeListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$addOnClick$2
                @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnItemChangeListener
                public void onItemRemove(int i) {
                }

                @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnItemChangeListener
                public void onItemClear() {
                    PublishInfo publishInfo;
                    publishInfo = TopicPublishActivity.this.getPublishInfo();
                    if (publishInfo != null) {
                        publishInfo.setSelectList(null);
                        publishInfo.setImgUrl("");
                        publishInfo.setVideoUrl("");
                        LinearLayout ll_add_media = (LinearLayout) TopicPublishActivity.this._$_findCachedViewById(R$id.ll_add_media);
                        Intrinsics.checkExpressionValueIsNotNull(ll_add_media, "ll_add_media");
                        ll_add_media.setVisibility(0);
                        RecyclerView recyclerView = (RecyclerView) TopicPublishActivity.this._$_findCachedViewById(R$id.recyclerView);
                        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
                        recyclerView.setVisibility(8);
                        TopicPublishActivity.this.checkIsPublish();
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            });
        }
        SelectGridImageAdapter selectGridImageAdapter3 = this.selectGridImageAdapter;
        if (selectGridImageAdapter3 != null) {
            selectGridImageAdapter3.setOnAddPicClickListener(new SelectGridImageAdapter.OnAddPicClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$addOnClick$3
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
                    r0 = r8.this$0.selectPicTypeUtil;
                 */
                @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnAddPicClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onAddPicClick() {
                    int i;
                    int i2;
                    SelectPicTypeUtil selectPicTypeUtil;
                    PublishInfo publishInfo;
                    SelectPicTypeUtil selectPicTypeUtil2;
                    PublishInfo publishInfo2;
                    i = TopicPublishActivity.this.publishType;
                    if (i == 1) {
                        selectPicTypeUtil2 = TopicPublishActivity.this.selectPicTypeUtil;
                        if (selectPicTypeUtil2 != null) {
                            publishInfo2 = TopicPublishActivity.this.getPublishInfo();
                            if (publishInfo2 != null) {
                                selectPicTypeUtil2.selectCommonPhoto(9, false, false, false, publishInfo2.getSelectList());
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                    } else {
                        i2 = TopicPublishActivity.this.publishType;
                        if (i2 == 2 && selectPicTypeUtil != null) {
                            publishInfo = TopicPublishActivity.this.getPublishInfo();
                            if (publishInfo != null) {
                                selectPicTypeUtil.selectCommonVideo(1, publishInfo.getSelectList());
                            } else {
                                Intrinsics.throwNpe();
                                throw null;
                            }
                        }
                    }
                }
            });
        }
        ((EditText) _$_findCachedViewById(R$id.et_title)).addTextChangedListener(new TextWatcher() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$addOnClick$4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkParameterIsNotNull(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkParameterIsNotNull(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                PublishInfo publishInfo;
                Intrinsics.checkParameterIsNotNull(s, "s");
                String obj = s.toString();
                int length = obj.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = obj.charAt(!z ? i : length) <= ' ';
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                String obj2 = obj.subSequence(i, length + 1).toString();
                publishInfo = TopicPublishActivity.this.getPublishInfo();
                if (publishInfo != null) {
                    publishInfo.setTitle(obj2);
                    TopicPublishActivity.this.checkIsPublish();
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
        });
        CheckBox checkBox = (CheckBox) _$_findCachedViewById(R$id.check_tip);
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(TopicPublishActivity$addOnClick$5.INSTANCE);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_publish);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.topic.view.TopicPublishActivity$addOnClick$6
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
                    if (r4 == 2) goto L14;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
                    if (r4.getSelectList().size() == 0) goto L30;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
                    r4 = (android.widget.CheckBox) r3.this$0._$_findCachedViewById(com.one.tomato.R$id.check_tip);
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, "check_tip");
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
                    if (r4.isChecked() != false) goto L26;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
                    com.one.tomato.utils.ToastUtil.showCenterToast(com.one.tomato.utils.AppUtil.getString(com.broccoli.bh.R.string.publish_post_guize));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
                    return;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
                    r4 = r3.this$0.getMContext();
                    r0 = r3.this$0.getPublishInfo();
                    com.one.tomato.service.TopicPublishService.startService(r4, r0);
                    r3.this$0.setResult(-1);
                    r3.this$0.finish();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
                    return;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view) {
                    PublishInfo publishInfo;
                    PublishInfo publishInfo2;
                    int i;
                    PublishInfo publishInfo3;
                    int i2;
                    PublishInfo publishInfo4;
                    int i3;
                    publishInfo = TopicPublishActivity.this.getPublishInfo();
                    if (publishInfo != null) {
                        if (!TextUtils.isEmpty(publishInfo.getTitle())) {
                            publishInfo2 = TopicPublishActivity.this.getPublishInfo();
                            if (publishInfo2 == null) {
                                Intrinsics.throwNpe();
                                throw null;
                            } else if (publishInfo2.getTitle().length() >= 4) {
                                i = TopicPublishActivity.this.publishType;
                                if (i != 1) {
                                    i3 = TopicPublishActivity.this.publishType;
                                }
                                publishInfo3 = TopicPublishActivity.this.getPublishInfo();
                                if (publishInfo3 != null) {
                                    if (publishInfo3.getSelectList() != null) {
                                        publishInfo4 = TopicPublishActivity.this.getPublishInfo();
                                        if (publishInfo4 == null) {
                                            Intrinsics.throwNpe();
                                            throw null;
                                        }
                                    }
                                    i2 = TopicPublishActivity.this.publishType;
                                    if (i2 == 1) {
                                        ToastUtil.showCenterToast(AppUtil.getString(R.string.publish_pelase_input_pic));
                                        return;
                                    } else {
                                        ToastUtil.showCenterToast(AppUtil.getString(R.string.publish_pelase_input_video));
                                        return;
                                    }
                                } else {
                                    Intrinsics.throwNpe();
                                    throw null;
                                }
                            }
                        }
                        ToastUtil.showCenterToast(AppUtil.getString(R.string.publish_pelase_input_title));
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PublishInfo getPublishInfo() {
        int i = this.publishType;
        if (i == 1) {
            return this.imagePublishInfo;
        }
        if (i == 2) {
            return this.videoPublishInfo;
        }
        if (i != 3) {
            return null;
        }
        return this.readPublishInfo;
    }

    private final void initPublishView() {
        SelectGridImageAdapter selectGridImageAdapter;
        String title;
        selectItem();
        PublishInfo publishInfo = getPublishInfo();
        if (this.publishType == 3) {
            EditText et_title = (EditText) _$_findCachedViewById(R$id.et_title);
            Intrinsics.checkExpressionValueIsNotNull(et_title, "et_title");
            TextPaint paint = et_title.getPaint();
            Intrinsics.checkExpressionValueIsNotNull(paint, "et_title.paint");
            paint.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            EditText et_title2 = (EditText) _$_findCachedViewById(R$id.et_title);
            Intrinsics.checkExpressionValueIsNotNull(et_title2, "et_title");
            TextPaint paint2 = et_title2.getPaint();
            Intrinsics.checkExpressionValueIsNotNull(paint2, "et_title.paint");
            paint2.setTypeface(Typeface.defaultFromStyle(0));
        }
        ArrayList<LocalMedia> arrayList = null;
        if (!TextUtils.isEmpty(publishInfo != null ? publishInfo.getTitle() : null)) {
            ((EditText) _$_findCachedViewById(R$id.et_title)).setText(publishInfo != null ? publishInfo.getTitle() : null);
            if (!(publishInfo == null || (title = publishInfo.getTitle()) == null)) {
                new TopicPublishActivity$initPublishView$$inlined$let$lambda$1(title, this);
            }
        } else {
            ((EditText) _$_findCachedViewById(R$id.et_title)).setText("");
        }
        if (this.publishType == 3) {
            RelativeLayout rl_media = (RelativeLayout) _$_findCachedViewById(R$id.rl_media);
            Intrinsics.checkExpressionValueIsNotNull(rl_media, "rl_media");
            rl_media.setVisibility(8);
            return;
        }
        RelativeLayout rl_media2 = (RelativeLayout) _$_findCachedViewById(R$id.rl_media);
        Intrinsics.checkExpressionValueIsNotNull(rl_media2, "rl_media");
        rl_media2.setVisibility(0);
        if (publishInfo != null) {
            arrayList = publishInfo.getSelectList();
        }
        if (arrayList == null || publishInfo.getSelectList().isEmpty()) {
            LinearLayout ll_add_media = (LinearLayout) _$_findCachedViewById(R$id.ll_add_media);
            Intrinsics.checkExpressionValueIsNotNull(ll_add_media, "ll_add_media");
            ll_add_media.setVisibility(0);
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
            recyclerView.setVisibility(8);
            return;
        }
        LinearLayout ll_add_media2 = (LinearLayout) _$_findCachedViewById(R$id.ll_add_media);
        Intrinsics.checkExpressionValueIsNotNull(ll_add_media2, "ll_add_media");
        ll_add_media2.setVisibility(8);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setVisibility(0);
        if (publishInfo.getPostType() == 1) {
            SelectGridImageAdapter selectGridImageAdapter2 = this.selectGridImageAdapter;
            if (selectGridImageAdapter2 != null) {
                selectGridImageAdapter2.setSelectMax(9);
            }
        } else if (publishInfo.getPostType() == 2) {
            SelectGridImageAdapter selectGridImageAdapter3 = this.selectGridImageAdapter;
            if (selectGridImageAdapter3 != null) {
                selectGridImageAdapter3.setSelectMax(1);
            }
        } else if (publishInfo.getPostType() == 4 && (selectGridImageAdapter = this.selectGridImageAdapter) != null) {
            selectGridImageAdapter.setSelectMax(1);
        }
        SelectGridImageAdapter selectGridImageAdapter4 = this.selectGridImageAdapter;
        if (selectGridImageAdapter4 != null) {
            selectGridImageAdapter4.setList(publishInfo.getSelectList());
        }
        SelectGridImageAdapter selectGridImageAdapter5 = this.selectGridImageAdapter;
        if (selectGridImageAdapter5 != null) {
            selectGridImageAdapter5.notifyDataSetChanged();
        }
    }

    private final void selectItem() {
        hideKeyBoard(this);
        checkIsPublish();
    }

    private final void initGridImgAdapter() {
        this.selectPicTypeUtil = new SelectPicTypeUtil(this);
        FullyGridLayoutManager fullyGridLayoutManager = new FullyGridLayoutManager(this, 3, 1, false);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(fullyGridLayoutManager);
        this.selectGridImageAdapter = new SelectGridImageAdapter(this);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setAdapter(this.selectGridImageAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIsPublish() {
        int i = this.publishType;
        if (i == 1 || i == 2) {
            PublishInfo publishInfo = getPublishInfo();
            if (publishInfo != null) {
                if (!TextUtils.isEmpty(publishInfo.getTitle())) {
                    PublishInfo publishInfo2 = getPublishInfo();
                    if (publishInfo2 == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (publishInfo2.getTitle().length() >= 4) {
                        PublishInfo publishInfo3 = getPublishInfo();
                        if (publishInfo3 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (publishInfo3.getSelectList() != null) {
                            PublishInfo publishInfo4 = getPublishInfo();
                            if (publishInfo4 == null) {
                                Intrinsics.throwNpe();
                                throw null;
                            } else if (publishInfo4.getSelectList().size() > 0) {
                                TextView tv_publish = (TextView) _$_findCachedViewById(R$id.tv_publish);
                                Intrinsics.checkExpressionValueIsNotNull(tv_publish, "tv_publish");
                                tv_publish.setBackground(ContextCompat.getDrawable(this, R.drawable.common_shape_solid_corner5_coloraccent));
                                return;
                            }
                        }
                    }
                }
                TextView tv_publish2 = (TextView) _$_findCachedViewById(R$id.tv_publish);
                Intrinsics.checkExpressionValueIsNotNull(tv_publish2, "tv_publish");
                tv_publish2.setBackground(ContextCompat.getDrawable(this, R.drawable.common_shape_solid_corner5_ffcbcb));
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        } else if (i == 3) {
            PublishInfo publishInfo5 = getPublishInfo();
            if (publishInfo5 != null) {
                if (!TextUtils.isEmpty(publishInfo5.getTitle())) {
                    PublishInfo publishInfo6 = getPublishInfo();
                    if (publishInfo6 == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (publishInfo6.getTitle().length() >= 4) {
                        TextView tv_publish3 = (TextView) _$_findCachedViewById(R$id.tv_publish);
                        Intrinsics.checkExpressionValueIsNotNull(tv_publish3, "tv_publish");
                        tv_publish3.setBackground(ContextCompat.getDrawable(this, R.drawable.common_shape_solid_corner5_coloraccent));
                        return;
                    }
                }
                TextView tv_publish4 = (TextView) _$_findCachedViewById(R$id.tv_publish);
                Intrinsics.checkExpressionValueIsNotNull(tv_publish4, "tv_publish");
                tv_publish4.setBackground(ContextCompat.getDrawable(this, R.drawable.common_shape_solid_corner5_ffcbcb));
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCheckTip() {
        int indexOf$default;
        int indexOf$default2;
        String string = AppUtil.getString(R.string.publish_post_tishi_2);
        SpannableString spannableString = new SpannableString(string);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#5B92E1"));
        Intrinsics.checkExpressionValueIsNotNull(string, "string");
        indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "《", 0, false, 6, (Object) null);
        indexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, "》", 0, false, 6, (Object) null);
        spannableString.setSpan(foregroundColorSpan, indexOf$default, indexOf$default2, 18);
        TextView text_agree = (TextView) _$_findCachedViewById(R$id.text_agree);
        Intrinsics.checkExpressionValueIsNotNull(text_agree, "text_agree");
        text_agree.setText(spannableString);
        if (PreferencesUtil.getInstance().getBoolean("publish_tip_check", true)) {
            PreferencesUtil.getInstance().putBoolean("publish_tip_check", true);
            CheckBox check_tip = (CheckBox) _$_findCachedViewById(R$id.check_tip);
            Intrinsics.checkExpressionValueIsNotNull(check_tip, "check_tip");
            check_tip.setChecked(true);
        } else {
            CheckBox check_tip2 = (CheckBox) _$_findCachedViewById(R$id.check_tip);
            Intrinsics.checkExpressionValueIsNotNull(check_tip2, "check_tip");
            check_tip2.setChecked(false);
        }
        Context mContext = getMContext();
        if (mContext != null) {
            PublishTipDialog publishTipDialog = new PublishTipDialog(mContext);
            publishTipDialog.dismissCallBack(new TopicPublishActivity$updateCheckTip$1(this));
            publishTipDialog.show();
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        SelectGridImageAdapter selectGridImageAdapter;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
            recyclerView.setVisibility(0);
            LinearLayout ll_add_media = (LinearLayout) _$_findCachedViewById(R$id.ll_add_media);
            Intrinsics.checkExpressionValueIsNotNull(ll_add_media, "ll_add_media");
            ll_add_media.setVisibility(8);
            ArrayList<LocalMedia> arrayList = new ArrayList<>();
            arrayList.addAll(PictureSelector.obtainMultipleResult(intent));
            Iterator<LocalMedia> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Log.i("图片-----》", it2.next().getPath());
            }
            PublishInfo publishInfo = getPublishInfo();
            if (publishInfo != null) {
                publishInfo.setSelectList(arrayList);
                PublishInfo publishInfo2 = getPublishInfo();
                if (publishInfo2 != null) {
                    if (publishInfo2.getPostType() == 1) {
                        SelectGridImageAdapter selectGridImageAdapter2 = this.selectGridImageAdapter;
                        if (selectGridImageAdapter2 != null) {
                            selectGridImageAdapter2.setSelectMax(9);
                        }
                    } else {
                        PublishInfo publishInfo3 = getPublishInfo();
                        if (publishInfo3 == null) {
                            Intrinsics.throwNpe();
                            throw null;
                        } else if (publishInfo3.getPostType() == 2 && (selectGridImageAdapter = this.selectGridImageAdapter) != null) {
                            selectGridImageAdapter.setSelectMax(1);
                        }
                    }
                    SelectGridImageAdapter selectGridImageAdapter3 = this.selectGridImageAdapter;
                    if (selectGridImageAdapter3 != null) {
                        selectGridImageAdapter3.setList(arrayList);
                    }
                    SelectGridImageAdapter selectGridImageAdapter4 = this.selectGridImageAdapter;
                    if (selectGridImageAdapter4 != null) {
                        selectGridImageAdapter4.notifyDataSetChanged();
                    }
                    checkIsPublish();
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }
}

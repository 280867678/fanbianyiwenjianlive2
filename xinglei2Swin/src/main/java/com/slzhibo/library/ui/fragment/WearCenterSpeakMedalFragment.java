package com.slzhibo.library.ui.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.ui.adapter.WearCenterSpeakMedalListAdapter;
import com.slzhibo.library.ui.adapter.WearCenterSpeakPrefixListAdapter;
import com.slzhibo.library.ui.presenter.WearCenterPresenter;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerWearCenterEmptyView;
import com.slzhibo.library.ui.view.iview.IWearCenterView;
import com.slzhibo.library.ui.view.span.FDynamicDrawableSpan;
import com.slzhibo.library.ui.view.span.NetImageSpan;
import com.slzhibo.library.ui.view.span.VerticalImageSpan;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class WearCenterSpeakMedalFragment extends BaseFragment<WearCenterPresenter> implements IWearCenterView {
    public static final int MEDAL_TYPE_OWN = 2;
    public static final int MEDAL_TYPE_USED = 1;
    public static final int PREFIX_TYPE_OWN = 2;
    public static final int PREFIX_TYPE_USED = 1;
    private final String MEDAL_TYPE = "MEDAL_TYPE";
    private final String PREFIX_TYPE = "PREFIX_TYPE";
    private String curMedalId;
    private String curPrefixId;
    private MedalEntity currentUsedMedal = null;
    private MedalEntity currentUsedPrefix = null;
    private String expGrade;
    private ImageView ivSpeakMedal;
    private ImageView ivSpeakPrefix;
    private List<String> marks;
    private WearCenterSpeakMedalListAdapter medalAdapter;
    private String name;
    private WearCenterSpeakPrefixListAdapter prefixAdapter;
    private RecyclerView rvSpeakMedal;
    private RecyclerView rvSpeakPrefix;
    private TextView tvEmptyMedal;
    private TextView tvEmptyPrefix;
    private TextView tvHaveSpeakMedal;
    private TextView tvHaveSpeakPrefix;
    private TextView tvMedalDesc;
    private TextView tvMedalEndTime;
    private TextView tvPrefixDesc;
    private TextView tvPrefixEndTime;
    private TextView tvPreview;
    private TextView tvSpeakMedalTip;
    private TextView tvSpeakPrefixTip;
    private TextView tvWearSpeakMedal;
    private TextView tvWearSpeakPrefix;
    private UserGradeView userGradeView;

    public void onAllDataFail() {
    }

    public void onResultError(int i) {
    }

    public static WearCenterSpeakMedalFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment wearCenterSpeakMedalFragment = new WearCenterSpeakMedalFragment();
        wearCenterSpeakMedalFragment.setArguments(bundle);
        return wearCenterSpeakMedalFragment;
    }

    protected WearCenterPresenter createPresenter() {
        return new WearCenterPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_achieve_fragment_speak_medal;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.tvSpeakMedalTip = (TextView) view.findViewById(R.id.tv_achieve_speak_medal_tip);
        this.tvSpeakPrefixTip = (TextView) view.findViewById(R.id.tv_achieve_speak_prefix_tip);
        this.ivSpeakMedal = (ImageView) view.findViewById(R.id.iv_achieve_wear_speak_medal);
        this.ivSpeakPrefix = (ImageView) view.findViewById(R.id.iv_achieve_wear_speak_prefix);
        this.tvEmptyMedal = (TextView) view.findViewById(R.id.tv_empty_wear_medal);
        this.tvEmptyPrefix = (TextView) view.findViewById(R.id.tv_empty_wear_prefix);
        this.rvSpeakMedal = (RecyclerView) view.findViewById(R.id.rv_achieve_speak_medal_list);
        this.rvSpeakPrefix = (RecyclerView) view.findViewById(R.id.rv_achieve_speak_prefix_list);
        this.tvWearSpeakMedal = (TextView) view.findViewById(R.id.tv_achieve_wear_speak_medal);
        this.tvWearSpeakPrefix = (TextView) view.findViewById(R.id.tv_achieve_wear_speak_prefix);
        this.tvHaveSpeakMedal = (TextView) view.findViewById(R.id.tv_achieve_have_speak_medal);
        this.tvHaveSpeakPrefix = (TextView) view.findViewById(R.id.tv_achieve_have_speak_prefix);
        this.tvPreview = (TextView) view.findViewById(R.id.tv_chat_text);
        this.tvPrefixDesc = (TextView) view.findViewById(R.id.tv_prefix_desc);
        this.tvPrefixEndTime = (TextView) view.findViewById(R.id.tv_prefix_endTime);
        this.tvMedalDesc = (TextView) view.findViewById(R.id.tv_medal_desc);
        this.tvMedalEndTime = (TextView) view.findViewById(R.id.tv_medal_endTime);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
        this.userGradeView.setVisibility(8);
        initData();
        initAdapter();
    }

    private void initData() {
        this.tvSpeakMedalTip.setText(Html.fromHtml(getString(R.string.fq_achieve_speak_medal_tip)));
        this.tvSpeakPrefixTip.setText(Html.fromHtml(getString(R.string.fq_achieve_speak_prefix_tip)));
        ((WearCenterPresenter) this.mPresenter).getAllData(this.mStateView);
    }

    private void initAdapter() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.medalAdapter = new WearCenterSpeakMedalListAdapter(R.layout.fq_achieve_item_wear_center_speak_medal_icon);
        this.rvSpeakMedal.setAdapter(this.medalAdapter);
        this.rvSpeakMedal.setLayoutManager(linearLayoutManager);
        this.rvSpeakMedal.addItemDecoration(new RVDividerHorizontalLinear(this.mContext, R.color.fq_colorWhite, 12.0f, false));
        this.medalAdapter.bindToRecyclerView(this.rvSpeakMedal);
        this.medalAdapter.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 47));
        this.medalAdapter.setOnItemClickListener(new -$$Lambda$WearCenterSpeakMedalFragment$Uj3xd6nGhgi9_AY0UkdiXAnTLzM());
        linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        this.prefixAdapter = new WearCenterSpeakPrefixListAdapter(R.layout.fq_achieve_item_wear_center_speak_prefix_icon);
        this.rvSpeakPrefix.setAdapter(this.prefixAdapter);
        this.rvSpeakPrefix.setLayoutManager(linearLayoutManager);
        this.rvSpeakPrefix.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 12.0f));
        this.prefixAdapter.bindToRecyclerView(this.rvSpeakPrefix);
        this.prefixAdapter.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 48));
        this.prefixAdapter.setOnItemClickListener(new -$$Lambda$WearCenterSpeakMedalFragment$CRVH8HduZtxJ3aD7qGDSflvkktU());
    }

    public /* synthetic */ void lambda$initAdapter$1$WearCenterSpeakMedalFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.currentUsedMedal == null) {
                ((WearCenterPresenter) this.mPresenter).equipWearCenter("MEDAL_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.newInstance(getString(R.string.fq_achieve_replace_wear), getString(R.string.fq_achieve_sure_replace_medal), R.color.fq_text_black, new -$$Lambda$WearCenterSpeakMedalFragment$2kNrQU6OPB6yToToQMqB1cMYP8M(this, medalEntity, i)).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$0$WearCenterSpeakMedalFragment(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).equipWearCenter("MEDAL_TYPE", true, medalEntity, i);
    }

    public /* synthetic */ void lambda$initAdapter$3$WearCenterSpeakMedalFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.currentUsedPrefix == null) {
                ((WearCenterPresenter) this.mPresenter).equipWearCenter("PREFIX_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.newInstance(getString(R.string.fq_achieve_replace_wear), getString(R.string.fq_achieve_sure_replace_prefix), R.color.fq_text_black, new -$$Lambda$WearCenterSpeakMedalFragment$Ktfi-d54ryda-BJNZB1zZAkTn9A(this, medalEntity, i)).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$null$2$WearCenterSpeakMedalFragment(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).equipWearCenter("PREFIX_TYPE", true, medalEntity, i);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$WearCenterSpeakMedalFragment$f_ygXev4aAGh5ldptnj8Sm0KKME());
        this.ivSpeakMedal.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                SureCancelDialog.newInstance(WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_sure_remove_medal), R.color.fq_text_black, new -$$Lambda$WearCenterSpeakMedalFragment$1$v60NZnhcaEi_4aH11sXPJne-KBA()).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
            }

            public /* synthetic */ void lambda$onClick$0$WearCenterSpeakMedalFragment$1(View view) {
                ((WearCenterPresenter) WearCenterSpeakMedalFragment.this.mPresenter).cancelWearCenter("MEDAL_TYPE", WearCenterSpeakMedalFragment.this.curMedalId);
            }
        });
        this.ivSpeakPrefix.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                SureCancelDialog.newInstance(WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R.string.fq_achieve_sure_remove_prefix), R.color.fq_text_black, new -$$Lambda$WearCenterSpeakMedalFragment$2$MzZ8Lr2IBDHRjougf5WmdLUb9Jo()).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
            }

            public /* synthetic */ void lambda$onClick$0$WearCenterSpeakMedalFragment$2(View view) {
                ((WearCenterPresenter) WearCenterSpeakMedalFragment.this.mPresenter).cancelWearCenter("PREFIX_TYPE", WearCenterSpeakMedalFragment.this.curPrefixId);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$4$WearCenterSpeakMedalFragment() {
        ((WearCenterPresenter) this.mPresenter).getAllData(this.mStateView);
    }

    public void onAllDataSuccess(Map<String, Object> map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            int i = -1;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        i = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        i = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        i = 2;
                        break;
                    }
                    break;
                case 52:
                    if (str.equals("4")) {
                        i = 3;
                        break;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        i = 4;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                if (obj instanceof Collection) {
                                    onPrefixDataSuccess(2, (List) obj);
                                }
                            }
                        } else if (obj instanceof Collection) {
                            onPrefixDataSuccess(1, (List) obj);
                        }
                    } else if (obj instanceof Collection) {
                        onMedalDataSuccess(2, (List) obj);
                    }
                } else if (obj instanceof Collection) {
                    onMedalDataSuccess(1, (List) obj);
                }
            } else if (obj instanceof ChatPreviewEntity) {
                onChatPreviewSuccess((ChatPreviewEntity) obj);
            }
        }
    }

    public void onChatPreviewSuccess(ChatPreviewEntity chatPreviewEntity) {
        this.name = chatPreviewEntity.name;
        this.expGrade = chatPreviewEntity.expGrade;
        this.marks = chatPreviewEntity.markUrls;
        setPreviewText();
    }

    public void onMedalDataSuccess(int i, List<MedalEntity> list) {
        if (i == 1) {
            if (list != null) {
                if (list.isEmpty() == 0) {
                    this.currentUsedMedal = (MedalEntity) list.get(0);
                    updateCurrentUsedMedalView(true);
                }
            }
            onMedalDataFail(1);
        } else if (i == 2) {
            if (list == null) {
                onMedalDataFail(2);
                return;
            }
            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(list.size())}));
            this.medalAdapter.setNewData(list);
        }
    }

    public void onMedalDataFail(int i) {
        if (i == 1) {
            updateCurrentUsedMedalView(false);
        } else if (i == 2) {
            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{"0"}));
        }
    }

    public void onPrefixDataSuccess(int i, List<MedalEntity> list) {
        if (i == 1) {
            if (list != null) {
                if (list.isEmpty() == 0) {
                    this.currentUsedPrefix = (MedalEntity) list.get(0);
                    updateCurrentUsedPrefixView(true);
                }
            }
            onPrefixDataFail(1);
        } else if (i == 2) {
            if (list == null) {
                onPrefixDataFail(2);
                return;
            }
            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(list.size())}));
            this.prefixAdapter.setNewData(list);
        }
    }

    public void onPrefixDataFail(int i) {
        if (i == 1) {
            updateCurrentUsedPrefixView(false);
        } else if (i == 2) {
            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{"0"}));
        }
    }

    public void onEquipSuccess(String str, boolean z, MedalEntity medalEntity, int i) {
        showToast(z ? R.string.fq_achieve_wear_replace_success : R.string.fq_achieve_wear_success);
        Object obj = -1;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958) {
                if (str.equals("MEDAL_TYPE") != null) {
                    obj = null;
                }
            }
        } else if (str.equals("PREFIX_TYPE") != null) {
            obj = 1;
        }
        if (obj == null) {
            this.medalAdapter.remove(i);
            if (z) {
                str = this.currentUsedMedal;
                if (str != null) {
                    this.medalAdapter.addData(str);
                }
            }
            this.currentUsedMedal = medalEntity;
            updateCurrentUsedMedalView(true);
            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.medalAdapter.getData().size())}));
        } else if (obj == 1) {
            this.prefixAdapter.remove(i);
            if (z) {
                str = this.currentUsedPrefix;
                if (str != null) {
                    this.prefixAdapter.addData(str);
                }
            }
            this.currentUsedPrefix = medalEntity;
            updateCurrentUsedPrefixView(true);
            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.prefixAdapter.getData().size())}));
        }
        ((WearCenterPresenter) this.mPresenter).getChatPreview();
    }

    public void onEquipFail(boolean z) {
        showToast(z ? R.string.fq_achieve_wear_replace_fail : R.string.fq_achieve_wear_fail);
    }

    public void onCancelWearCenterSuccess(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958) {
                if (str.equals("MEDAL_TYPE") != null) {
                    str = null;
                    if (str != null) {
                        updateCurrentUsedMedalView(false);
                        str = this.currentUsedMedal;
                        if (str != null) {
                            this.medalAdapter.addData(str);
                            this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.medalAdapter.getData().size())}));
                            this.currentUsedMedal = null;
                        }
                    } else if (str != 1) {
                        updateCurrentUsedPrefixView(false);
                        str = this.currentUsedPrefix;
                        if (str != null) {
                            this.prefixAdapter.addData(str);
                            this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.prefixAdapter.getData().size())}));
                            this.currentUsedPrefix = null;
                        }
                    }
                    ((WearCenterPresenter) this.mPresenter).getChatPreview();
                }
            }
        } else if (str.equals("PREFIX_TYPE") != null) {
            str = true;
            if (str != null) {
                updateCurrentUsedMedalView(false);
                str = this.currentUsedMedal;
                if (str != null) {
                    this.medalAdapter.addData(str);
                    this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.medalAdapter.getData().size())}));
                    this.currentUsedMedal = null;
                }
            } else if (str != 1) {
                updateCurrentUsedPrefixView(false);
                str = this.currentUsedPrefix;
                if (str != null) {
                    this.prefixAdapter.addData(str);
                    this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.prefixAdapter.getData().size())}));
                    this.currentUsedPrefix = null;
                }
            }
            ((WearCenterPresenter) this.mPresenter).getChatPreview();
        }
        str = -1;
        if (str != null) {
            updateCurrentUsedMedalView(false);
            str = this.currentUsedMedal;
            if (str != null) {
                this.medalAdapter.addData(str);
                this.tvHaveSpeakMedal.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.medalAdapter.getData().size())}));
                this.currentUsedMedal = null;
            }
        } else if (str != 1) {
            updateCurrentUsedPrefixView(false);
            str = this.currentUsedPrefix;
            if (str != null) {
                this.prefixAdapter.addData(str);
                this.tvHaveSpeakPrefix.setText(getString(R.string.fq_achieve_already_have, new Object[]{String.valueOf(this.prefixAdapter.getData().size())}));
                this.currentUsedPrefix = null;
            }
        }
        ((WearCenterPresenter) this.mPresenter).getChatPreview();
    }

    public void onCancelWearCenterFail() {
        showToast(R.string.fq_achieve_drop_wear_fail);
    }

    private void updateCurrentUsedMedalView(boolean z) {
        switchMedalForUsed(z);
        String str = "0";
        if (z) {
            z = this.currentUsedMedal;
            if (z) {
                this.curMedalId = z.markId;
                this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{"1"})));
                GlideUtils.loadImage(this.mContext, this.ivSpeakMedal, this.currentUsedMedal.markUrl, R.drawable.fq_ic_placeholder_avatar);
                this.tvMedalDesc.setText(this.currentUsedMedal.desc);
                if (TextUtils.isEmpty(this.currentUsedMedal.getEndTimeStr())) {
                    this.tvMedalEndTime.setText(R.string.fq_achieve_get_achieve_forever_valid);
                } else {
                    this.tvMedalEndTime.setText(getString(R.string.fq_achieve_wear_center_end_time_2, new Object[]{this.currentUsedMedal.getEndTimeStr()}));
                }
                return;
            }
            switchMedalForUsed(false);
            this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{str})));
            return;
        }
        this.tvWearSpeakMedal.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{str})));
    }

    private void updateCurrentUsedPrefixView(boolean z) {
        switchPrefixForUsed(z);
        String str = "0";
        if (z) {
            z = this.currentUsedPrefix;
            if (z) {
                this.curPrefixId = z.markId;
                this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{"1"})));
                GlideUtils.loadImage(this.mContext, this.ivSpeakPrefix, this.currentUsedPrefix.markUrl, R.drawable.fq_shape_default_cover_bg);
                this.tvPrefixDesc.setText(this.currentUsedPrefix.desc);
                if (TextUtils.isEmpty(this.currentUsedPrefix.getEndTimeStr())) {
                    this.tvPrefixEndTime.setText(R.string.fq_achieve_get_achieve_forever_valid);
                } else {
                    this.tvPrefixEndTime.setText(getString(R.string.fq_achieve_wear_center_end_time, new Object[]{this.currentUsedPrefix.getEndTimeStr()}));
                }
                return;
            }
            switchPrefixForUsed(false);
            this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{str})));
            return;
        }
        this.tvWearSpeakPrefix.setText(Html.fromHtml(getString(R.string.fq_achieve_already_wear, new Object[]{str})));
    }

    public void switchMedalForUsed(boolean z) {
        int i = 8;
        this.tvEmptyMedal.setVisibility(z ? 8 : 0);
        this.ivSpeakMedal.setVisibility(z ? 0 : 8);
        this.tvMedalDesc.setVisibility(z ? 0 : 8);
        TextView textView = this.tvMedalEndTime;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void switchPrefixForUsed(boolean z) {
        int i = 8;
        this.tvEmptyPrefix.setVisibility(z ? 8 : 0);
        this.ivSpeakPrefix.setVisibility(z ? 0 : 8);
        this.tvPrefixDesc.setVisibility(z ? 0 : 8);
        TextView textView = this.tvPrefixEndTime;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    private void setIcon(IconEntity iconEntity, SpannableString spannableString) {
        List list = iconEntity.urls;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = (i + 2) - 1;
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                spannableString.setSpan(new VerticalImageSpan(iconEntity.userGradeDrawable), i, i3, 33);
            } else {
                View view = this.tvPreview;
                if (view != null) {
                    FDynamicDrawableSpan netImageSpan = new NetImageSpan(view);
                    netImageSpan.setUrl(str);
                    netImageSpan.setHeight(ConvertUtils.dp2px(22.0f));
                    spannableString.setSpan(netImageSpan, i, i3, 33);
                }
            }
            i = i3 + 1;
        }
    }

    private void setPreviewText() {
        IconEntity iconEntity = getIconEntity(this.userGradeView);
        int length = iconEntity.value.length();
        int length2 = (this.name.length() + length) + 3;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(iconEntity.value);
        stringBuffer.append(this.name);
        stringBuffer.append(" : 山川异域，风月同天！");
        iconEntity.value = stringBuffer.toString();
        CharSequence spannableString = new SpannableString(iconEntity.value);
        setIcon(iconEntity, spannableString);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.fq_live_msg_audience_color)), length, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.fq_live_msg_white_color)), length2, iconEntity.value.length(), 33);
        this.tvPreview.setText(spannableString);
    }

    private Drawable formatDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    private IconEntity getIconEntity(UserGradeView userGradeView) {
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.marks.size(); i++) {
            String str = (String) this.marks.get(i);
            boolean equals = TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY);
            String str2 = ConstantUtils.PLACEHOLDER_STR_TWO;
            if (equals) {
                userGradeView.initUserGradeMsg(this.expGrade, true);
                Bitmap viewBitmap = getViewBitmap(userGradeView);
                if (viewBitmap != null) {
                    iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                    if (iconEntity.userGradeDrawable != null) {
                        stringBuffer.append(str2);
                        iconEntity.urls.add(str);
                    }
                }
            } else if (!TextUtils.isEmpty(str)) {
                stringBuffer.append(str2);
                iconEntity.urls.add(str);
            }
        }
        iconEntity.value = stringBuffer.toString();
        return iconEntity;
    }

    private android.graphics.Bitmap getViewBitmap(android.view.View r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r2 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r4.measure(r1, r2);	 Catch:{ Exception -> 0x0023 }
        r1 = r4.getMeasuredWidth();	 Catch:{ Exception -> 0x0023 }
        r2 = r4.getMeasuredHeight();	 Catch:{ Exception -> 0x0023 }
        r4.layout(r0, r0, r1, r2);	 Catch:{ Exception -> 0x0023 }
        r4.buildDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r4 = r4.getDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r4 = android.graphics.Bitmap.createBitmap(r4);	 Catch:{ Exception -> 0x0023 }
        return r4;
    L_0x0023:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment.getViewBitmap(android.view.View):android.graphics.Bitmap");
    }
}

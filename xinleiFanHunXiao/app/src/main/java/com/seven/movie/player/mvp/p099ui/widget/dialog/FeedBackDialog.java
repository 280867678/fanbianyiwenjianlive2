package com.seven.movie.player.mvp.p099ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.player.C5252R;
import com.seven.movie.player.mvp.model.FeedBackModel;
import com.seven.movie.player.mvp.p099ui.adapter.FeedBackAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.FeedBackDialog */
/* loaded from: classes2.dex */
public class FeedBackDialog extends Dialog implements DialogInterface.OnShowListener {
    private String address;
    private EditText etQuestion;
    private FeedBackAdapter feedBackAdapter;

    /* renamed from: id */
    private int f2663id;
    List<ResourceEntity> mList;
    private RecyclerView rvProblem;
    private int selectId;
    private Integer sortNum;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvTitle;
    private PVideoDetail videoDetail;
    private String videoRes;
    private String videoSize;

    public FeedBackDialog(@NonNull Context context, PVideoDetail pVideoDetail, int i, String str, String str2, String str3, int i2) {
        super(context, C4054R.C4062style.Dialog_base);
        this.videoDetail = pVideoDetail;
        this.f2663id = i;
        this.address = str;
        this.videoSize = str2;
        this.videoRes = str3;
        this.sortNum = Integer.valueOf(i2);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5252R.C5259layout.dialog_player_feedback);
        initView();
        setupView();
        getWindow().setWindowAnimations(C4054R.C4062style.dialogWindowAnim);
        setOnShowListener(this);
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(C5252R.C5257id.tv_title);
        this.rvProblem = (RecyclerView) findViewById(C5252R.C5257id.rv_problem);
        this.etQuestion = (EditText) findViewById(C5252R.C5257id.et_question);
        this.tvCancel = (TextView) findViewById(C5252R.C5257id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(C5252R.C5257id.tv_confirm);
        this.etQuestion.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.FeedBackDialog.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                FeedBackDialog.this.etQuestion.setSelected(z);
            }
        });
    }

    private void setupView() {
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.-$$Lambda$FeedBackDialog$cl-qhKtmzBCjQhFQgcpyR70S1lQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackDialog.this.lambda$setupView$0$FeedBackDialog(view);
            }
        });
        this.tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.-$$Lambda$FeedBackDialog$-JdwSmMu2Ih94FwoBmjIw6YAaGk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackDialog.this.lambda$setupView$1$FeedBackDialog(view);
            }
        });
        this.etQuestion.setFilters(new InputFilter[]{new InputFilter.LengthFilter(25)});
        this.rvProblem.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.feedBackAdapter = new FeedBackAdapter(C5252R.C5259layout.item_player_download_resolution);
        this.rvProblem.setAdapter(this.feedBackAdapter);
        List asList = Arrays.asList(getContext().getResources().getStringArray(C5252R.array.feedback_string));
        List asList2 = Arrays.asList(getContext().getResources().getStringArray(C5252R.array.feedback_ids));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < asList.size(); i++) {
            arrayList.add(new FeedBackModel((String) asList.get(i), (String) asList2.get(i)));
        }
        this.feedBackAdapter.refreshData(arrayList, 0);
    }

    public /* synthetic */ void lambda$setupView$0$FeedBackDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$setupView$1$FeedBackDialog(View view) {
        if (this.feedBackAdapter.getSelect().size() == 0) {
            ToastUtils.showShort("请选择");
            return;
        }
        KeyboardUtils.hideSoftInput(this.etQuestion);
        dismiss();
        EventBus.getDefault().post(initRequest(), EventBusHub.SUBMIT_FEEDBACK);
    }

    private Feedbackq initRequest() {
        Feedbackq feedbackq = new Feedbackq();
        feedbackq.setContent(this.etQuestion.getText().toString().trim());
        feedbackq.setTypeList(this.feedBackAdapter.getSelectList());
        feedbackq.setEpisodeId(Long.valueOf(this.f2663id));
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            feedbackq.setVideoName(StringUtils.emptyString(pVideoDetail.getName()));
            feedbackq.setVideoId(this.videoDetail.getId());
        }
        feedbackq.setPlayUrl(this.address);
        feedbackq.setVideoRes(this.videoRes);
        feedbackq.setVideoSize(this.videoSize);
        feedbackq.setSortNum(this.sortNum.intValue());
        return feedbackq;
    }

    public void clearState() {
        this.feedBackAdapter.clearState();
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        EditText editText = this.etQuestion;
        if (editText != null) {
            editText.clearFocus();
        }
    }
}

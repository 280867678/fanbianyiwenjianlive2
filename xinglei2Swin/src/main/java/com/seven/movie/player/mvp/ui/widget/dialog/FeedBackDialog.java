package com.seven.movie.player.mvp.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnShowListener;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.view.View;
import android.view.View.OnFocusChangeListener;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.model.FeedBackModel;
import com.seven.movie.player.mvp.ui.adapter.FeedBackAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.EventBus;

public class FeedBackDialog extends Dialog implements OnShowListener {
    private String address;
    private EditText etQuestion;
    private FeedBackAdapter feedBackAdapter;
    private int id;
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
        super(context, R$style.Dialog_base);
        this.videoDetail = pVideoDetail;
        this.id = i;
        this.address = str;
        this.videoSize = str2;
        this.videoRes = str3;
        this.sortNum = Integer.valueOf(i2);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_player_feedback);
        initView();
        setupView();
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        setOnShowListener(this);
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.rvProblem = (RecyclerView) findViewById(R.id.rv_problem);
        this.etQuestion = (EditText) findViewById(R.id.et_question);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.tvConfirm = (TextView) findViewById(R.id.tv_confirm);
        this.etQuestion.setOnFocusChangeListener(new OnFocusChangeListener() {
            public void onFocusChange(View view, boolean z) {
                FeedBackDialog.this.etQuestion.setSelected(z);
            }
        });
    }

    private void setupView() {
        this.tvCancel.setOnClickListener(new -$$Lambda$FeedBackDialog$cl-qhKtmzBCjQhFQgcpyR70S1lQ());
        this.tvConfirm.setOnClickListener(new -$$Lambda$FeedBackDialog$-JdwSmMu2Ih94FwoBmjIw6YAaGk());
        this.etQuestion.setFilters(new InputFilter[]{new LengthFilter(25)});
        this.rvProblem.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.feedBackAdapter = new FeedBackAdapter(R.layout.item_player_download_resolution);
        this.rvProblem.setAdapter(this.feedBackAdapter);
        List asList = Arrays.asList(getContext().getResources().getStringArray(R.array.feedback_string));
        List asList2 = Arrays.asList(getContext().getResources().getStringArray(R.array.feedback_ids));
        List arrayList = new ArrayList();
        for (int i = 0; i < asList.size(); i++) {
            arrayList.add(new FeedBackModel((String) asList.get(i), (String) asList2.get(i)));
        }
        this.feedBackAdapter.refreshData(arrayList, 0);
    }

    public /* synthetic */ void lambda$setupView$0$FeedBackDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$setupView$1$FeedBackDialog(View view) {
        if (this.feedBackAdapter.getSelect().size() == null) {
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
        feedbackq.setEpisodeId(Long.valueOf((long) this.id));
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

    public void onShow(DialogInterface dialogInterface) {
        dialogInterface = this.etQuestion;
        if (dialogInterface != null) {
            dialogInterface.clearFocus();
        }
    }
}

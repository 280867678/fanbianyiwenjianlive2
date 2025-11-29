package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.p005v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.BaseModel;
import com.one.tomato.mvp.p080ui.peripheral.adapter.CommonBaseAdapter;
import com.one.tomato.mvp.p080ui.peripheral.adapter.ViewHolder;
import com.one.tomato.net.TomatoCallback;
import com.one.tomato.net.TomatoParams;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter;
import com.one.tomato.thirdpart.pictureselector.SelectPicTypeUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.NoScrollListView;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_post_report)
/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PostAndMemberReportActivity */
public class PostAndMemberReportActivity extends BaseActivity {
    private String businessType;
    @ViewInject(R.id.et_input)
    private EditText et_input;

    /* renamed from: id */
    private int f1767id;
    private String imgUrl;
    private String lfid;
    @ViewInject(R.id.listView)
    private NoScrollListView listView;
    @ViewInject(R.id.recyclerView)
    private RecyclerView recyclerView;
    private CommonBaseAdapter<String> reportAdapter;
    private int reportItem = -1;
    private String[] reportItems;
    private SelectGridImageAdapter selectGridImageAdapter;
    private List<LocalMedia> selectList = new ArrayList();
    private SelectPicTypeUtil selectPicTypeUtil;
    private TTUtil ttUtil;
    @ViewInject(R.id.tv_desc_length)
    private TextView tv_desc_length;
    @ViewInject(R.id.tv_desc_tip)
    private TextView tv_desc_tip;
    private ArrayList<LocalMedia> uploadSuccessList = new ArrayList<>();

    public static void startActivity(Context context, String str, int i) {
        Intent intent = new Intent(context, PostAndMemberReportActivity.class);
        intent.putExtra("business", str);
        intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
        context.startActivity(intent);
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, PostAndMemberReportActivity.class);
        intent.putExtra("business", str);
        intent.putExtra("lf_id", str2);
        context.startActivity(intent);
    }

    public static void startActivity(Context context, String str, int i, int i2, int i3) {
        Intent intent = new Intent(context, PostAndMemberReportActivity.class);
        intent.putExtra("business", str);
        intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
        intent.putExtra("down_post", i2);
        intent.putExtra("comment_id", i3);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.businessType = getIntent().getExtras().getString("business");
        this.f1767id = getIntent().getExtras().getInt(DatabaseFieldConfigLoader.FIELD_NAME_ID);
        getIntent().getExtras().getInt("down_post");
        getIntent().getExtras().getInt("comment_id");
        this.lfid = getIntent().getExtras().getString("lf_id");
        initView();
        initReportAdapter();
        initGridImgAdapter();
    }

    private void initView() {
        String str = this.businessType;
        if (((str.hashCode() == 3437292 && str.equals("peri")) ? (char) 0 : 65535) == 0) {
            this.titleTV.setText(AppUtil.getString(R.string.report_lf));
            this.reportItems = getResources().getStringArray(R.array.report_peri);
        }
        this.rightTV.setVisibility(0);
        this.rightTV.setText(R.string.common_commit);
        this.et_input.addTextChangedListener(new TextWatcher() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24691 */

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                int length = editable.toString().length();
                PostAndMemberReportActivity.this.tv_desc_length.setText(AppUtil.getString(R.string.report_desc_length, Integer.valueOf(length), 200));
            }
        });
        this.rightTV.setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.View$OnClickListenerC24702 */

            public void onClick(View view) {
                if (PostAndMemberReportActivity.this.selectList.size() > 0) {
                    PostAndMemberReportActivity.this.uploadImg();
                } else {
                    PostAndMemberReportActivity.this.commit();
                }
            }
        });
    }

    private void initReportAdapter() {
        this.reportAdapter = new CommonBaseAdapter<String>(this, Arrays.asList(this.reportItems), R.layout.item_report_post_or_member) {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24713 */

            public void convert(ViewHolder viewHolder, String str, int i) {
                CheckBox checkBox = (CheckBox) viewHolder.getView(R.id.checkbox);
                ((TextView) viewHolder.getView(R.id.textView)).setText(str);
                if (PostAndMemberReportActivity.this.reportItem == i) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
            }
        };
        this.listView.setAdapter((ListAdapter) this.reportAdapter);
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24724 */

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (PostAndMemberReportActivity.this.reportItem != i) {
                    PostAndMemberReportActivity.this.reportItem = i;
                    PostAndMemberReportActivity.this.reportAdapter.notifyDataSetChanged();
                    if (!"member".equals(PostAndMemberReportActivity.this.businessType)) {
                        return;
                    }
                    if (PostAndMemberReportActivity.this.reportItem == PostAndMemberReportActivity.this.reportItems.length - 1) {
                        PostAndMemberReportActivity.this.tv_desc_tip.setText(R.string.report_desc_tip_y);
                    } else {
                        PostAndMemberReportActivity.this.tv_desc_tip.setText(R.string.report_desc_tip_n);
                    }
                }
            }
        });
    }

    private void initGridImgAdapter() {
        this.selectPicTypeUtil = new SelectPicTypeUtil(this);
        this.recyclerView.setLayoutManager(new FullyGridLayoutManager(this, 4, 1, false));
        this.selectGridImageAdapter = new SelectGridImageAdapter(this);
        this.selectGridImageAdapter.setAdd_mark_img_bg_id(getResources().getColor(R.color.white));
        this.selectGridImageAdapter.setSelectMax(4);
        this.recyclerView.setAdapter(this.selectGridImageAdapter);
        this.selectGridImageAdapter.setOnItemClickListener(new SelectGridImageAdapter.OnItemClickListener() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24735 */

            @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnItemClickListener
            public void onItemClick(int i, View view) {
                PictureSelector.create(PostAndMemberReportActivity.this).themeStyle(2131821180).openExternalPreview(i, PostAndMemberReportActivity.this.selectList);
            }
        });
        this.selectGridImageAdapter.setOnAddPicClickListener(new SelectGridImageAdapter.OnAddPicClickListener() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24746 */

            @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnAddPicClickListener
            public void onAddPicClick() {
                PostAndMemberReportActivity.this.selectPicTypeUtil.selectCommonPhoto(4, false, false, false, PostAndMemberReportActivity.this.selectList);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void commit() {
        char c = 65535;
        if (this.reportItem == -1) {
            ToastUtil.showCenterToast((int) R.string.report_select_first);
            return;
        }
        String trim = this.et_input.getText().toString().trim();
        int i = 1;
        if (("member".equals(this.businessType) || "down_post".equals(this.businessType) || "down_comment".equals(this.businessType)) && this.reportItem == this.reportItems.length - 1 && TextUtils.isEmpty(trim)) {
            ToastUtil.showCenterToast((int) R.string.report_desc_tip_y);
            return;
        }
        TomatoParams tomatoParams = new TomatoParams(DomainServer.getInstance().getServerUrl(), "/app/record/report/add");
        if ("peri".equals(this.businessType)) {
            tomatoParams.addParameter("lfId", this.lfid);
        }
        showWaitingDialog();
        tomatoParams.addParameter("reportId", Integer.valueOf(this.f1767id));
        int i2 = this.reportItem + 1;
        if ("member".equals(this.businessType) && this.reportItem == this.reportItems.length - 1) {
            i2 = 0;
        }
        tomatoParams.addParameter("type", Integer.valueOf(i2));
        String str = this.businessType;
        switch (str.hashCode()) {
            case -1077769574:
                if (str.equals("member")) {
                    c = 2;
                    break;
                }
                break;
            case 3437292:
                if (str.equals("peri")) {
                    c = 3;
                    break;
                }
                break;
            case 3446944:
                if (str.equals("post")) {
                    c = 0;
                    break;
                }
                break;
            case 950398559:
                if (str.equals("comment")) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c != 0) {
            i = c != 1 ? c != 2 ? c != 3 ? 0 : 6 : 4 : 2;
        }
        tomatoParams.addParameter("source", Integer.valueOf(i));
        tomatoParams.addParameter("reason", trim);
        tomatoParams.addParameter("imageUrl", this.imgUrl);
        tomatoParams.addParameter("createMemberId", Integer.valueOf(DBUtil.getMemberId()));
        tomatoParams.post(new TomatoCallback(this, 2));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void uploadImg() {
        this.ttUtil = new TTUtil(1, new TTUtil.UploadFileToTTListener() {
            /* class com.one.tomato.mvp.p080ui.peripheral.view.PostAndMemberReportActivity.C24757 */

            @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
            public void start() {
                PostAndMemberReportActivity.this.showWaitingDialog();
            }

            @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
            public void uploadSuccess(LocalMedia localMedia) {
                PostAndMemberReportActivity.this.uploadSuccessList.add(localMedia);
                if (PostAndMemberReportActivity.this.uploadSuccessList.size() == PostAndMemberReportActivity.this.selectList.size()) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < PostAndMemberReportActivity.this.uploadSuccessList.size(); i++) {
                        String ceph = PostAndMemberReportActivity.this.ttUtil.getCeph((LocalMedia) PostAndMemberReportActivity.this.uploadSuccessList.get(i));
                        sb.append("/");
                        sb.append(PostAndMemberReportActivity.this.ttUtil.getBucketName());
                        sb.append("/");
                        sb.append(ceph);
                        if (i < PostAndMemberReportActivity.this.uploadSuccessList.size() - 1) {
                            sb.append(";");
                        }
                    }
                    PostAndMemberReportActivity.this.imgUrl = sb.toString();
                    PostAndMemberReportActivity.this.commit();
                }
            }

            @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
            public void uploadFail() {
                PostAndMemberReportActivity.this.hideWaitingDialog();
                ToastUtil.showCenterToast((int) R.string.common_upload_img_fail);
            }
        });
        this.ttUtil.getStsToken(this.selectList);
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        hideWaitingDialog();
        if (message.what == 2) {
            ToastUtil.showCenterToast((int) R.string.report_success);
            finish();
        }
    }

    @Override // com.one.tomato.net.ResponseObserver, com.one.tomato.base.BaseActivity
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            List<LocalMedia> obtainMultipleResult = PictureSelector.obtainMultipleResult(intent);
            for (LocalMedia localMedia : obtainMultipleResult) {
                Log.i("图片-----》", localMedia.getPath());
            }
            this.selectList.clear();
            this.selectList.addAll(obtainMultipleResult);
            this.selectGridImageAdapter.setList(this.selectList);
            this.selectGridImageAdapter.notifyDataSetChanged();
        }
    }
}

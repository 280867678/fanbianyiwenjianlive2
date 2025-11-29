package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonres.utils.ComUtils;
import com.seven.movie.commonres.utils.ContryUtils;
import com.seven.movie.commonres.utils.XMLUtils;
import com.seven.movie.commonres.widget.FloatingItemDecoration;
import com.seven.movie.commonres.widget.SideBar;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.adapter.SearchCountryNumAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.USER_STATE_NUM)
/* renamed from: com.seven.movie.user.mvp.ui.activity.SearchStateNumActivity */
/* loaded from: classes6.dex */
public class SearchStateNumActivity extends AppCompatActivity implements SearchCountryNumAdapter.OnItemClickListener, FloatingItemDecoration.onScrollListener {
    @BindView(2131427611)
    EditText etSeatch;
    @BindView(2131427677)
    LinearLayout flSearch;
    private FloatingItemDecoration floatingItemDecoration;
    @BindView(2131427733)
    ImageView ivCancel;
    @BindView(2131428355)
    StatusBar mStatusBar;
    @BindView(2131428807)
    TextView mTvCancel;
    private SearchCountryNumAdapter normalAdapter;
    RecyclerView rVnormal;
    RecyclerView rvSearch;
    private SearchCountryNumAdapter searchAdapter;
    private FloatingItemDecoration searchDecoration;
    @BindView(2131428388)
    SideBar sidrbar;
    private LinkedHashMap<Integer, String> keys = new LinkedHashMap<>();
    private LinkedHashMap<String, Integer> values = new LinkedHashMap<>();
    private LinkedHashMap<String, Integer> postions = new LinkedHashMap<>();
    private List<String> normalList = new ArrayList();
    private List<String> searchList = new ArrayList();
    private LinkedHashMap<Integer, String> searchKeys = new LinkedHashMap<>();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5749R.C5756layout.activity_search_state_num);
        ButterKnife.bind(this);
        initView();
        initData();
    }

    private void initView() {
        this.rVnormal = (RecyclerView) findViewById(C5749R.C5754id.f3002rv);
        this.rvSearch = (RecyclerView) findViewById(C5749R.C5754id.rv_search);
        this.mStatusBar.setWhiteToBlackImmersive(this);
        this.mStatusBar.setTitleColor(C5749R.C5752color.text_title);
        this.mStatusBar.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$SearchStateNumActivity$B-rG1W7iUOXq9-QhZtJk7PI-tOo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchStateNumActivity.this.lambda$initView$0$SearchStateNumActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$SearchStateNumActivity(View view) {
        finish();
    }

    public void initData() {
        this.etSeatch.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.SearchStateNumActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(editable.toString())) {
                    SearchStateNumActivity.this.sidrbar.setVisibility(0);
                    SearchStateNumActivity.this.rVnormal.setVisibility(0);
                    SearchStateNumActivity.this.rvSearch.setVisibility(8);
                    return;
                }
                SearchStateNumActivity.this.sidrbar.setVisibility(8);
                SearchStateNumActivity.this.rvSearch.setVisibility(0);
                SearchStateNumActivity.this.rVnormal.setVisibility(8);
                SearchStateNumActivity.this.searchNewXml(editable.toString().toLowerCase());
            }
        });
        this.etSeatch.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$SearchStateNumActivity$CnvXkyYo9ydfmJx15IKf9yLk9WE
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SearchStateNumActivity.this.lambda$initData$1$SearchStateNumActivity(view, z);
            }
        });
        this.etSeatch.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$SearchStateNumActivity$HtUEvQExTc-I0zHxk6nFZ-lnQTM
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SearchStateNumActivity.this.lambda$initData$2$SearchStateNumActivity(textView, i, keyEvent);
            }
        });
        initContry(this);
        this.floatingItemDecoration = new FloatingItemDecoration(this, 0, 0.0f, 0.0f);
        this.floatingItemDecoration.setOnScrollListener(this);
        this.floatingItemDecoration.setKeys(this.keys);
        this.floatingItemDecoration.setmTitleHeight((int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        this.rVnormal.addItemDecoration(this.floatingItemDecoration);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.rVnormal.setLayoutManager(linearLayoutManager);
        this.normalAdapter = new SearchCountryNumAdapter(this);
        this.normalAdapter.setPosKey(this.keys);
        this.normalAdapter.setOnItemClickListener(this);
        this.rVnormal.setAdapter(this.normalAdapter);
        this.rVnormal.setHasFixedSize(true);
        this.normalAdapter.setData(this.normalList);
        initSearch();
        this.sidrbar.setOnTouchingLetterChangedListener(new SideBar.OnTouchingLetterChangedListener() { // from class: com.seven.movie.user.mvp.ui.activity.SearchStateNumActivity.2
            @Override // com.seven.movie.commonres.widget.SideBar.OnTouchingLetterChangedListener
            public void onTouchingLetterChanged(String str) {
                if (SearchStateNumActivity.this.values.containsKey(str)) {
                    ComUtils.MoveToPosition((LinearLayoutManager) SearchStateNumActivity.this.rVnormal.getLayoutManager(), ((Integer) SearchStateNumActivity.this.values.get(str)).intValue());
                }
            }
        });
        this.mTvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.SearchStateNumActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchStateNumActivity.this.finish();
            }
        });
    }

    public /* synthetic */ void lambda$initData$1$SearchStateNumActivity(View view, boolean z) {
        if (z) {
            setEtGravity(3);
        } else {
            setEtGravity(17);
        }
    }

    public /* synthetic */ boolean lambda$initData$2$SearchStateNumActivity(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        ComUtils.hideSoftKeyboard(this, textView);
        if (!TextUtils.isEmpty(this.etSeatch.getText().toString())) {
            return true;
        }
        this.etSeatch.clearFocus();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        XMLUtils.releaseRootElement();
    }

    public void searchXml(String str) {
        this.searchList.clear();
        this.searchList.addAll(XMLUtils.searchCountryByName(str, this));
        this.searchAdapter.setData(this.searchList);
    }

    public void searchNewXml(String str) {
        this.searchList.clear();
        this.searchKeys.clear();
        this.searchList.addAll(XMLUtils.searchCountryByName(str, this));
        this.searchKeys = XMLUtils.searchCountryKeys(str, this);
        this.searchDecoration.setKeys(this.searchKeys);
        this.searchAdapter.setPosKey(this.searchKeys);
        this.searchAdapter.setData(this.searchList);
    }

    public void initContry(Context context) {
        try {
            JSONArray jSONArray = new JSONArray(ContryUtils.getContryInfo(context));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.postions.put(next, Integer.valueOf(i));
                    this.keys.put(Integer.valueOf(this.normalList.size()), next);
                    this.values.put(next, Integer.valueOf(this.normalList.size()));
                    JSONArray jSONArray2 = jSONObject.getJSONArray(next);
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        this.normalList.add(jSONArray2.getString(i2));
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void initSearch() {
        this.searchDecoration = new FloatingItemDecoration(this, 0, 0.0f, 0.0f);
        this.searchDecoration.setOnScrollListener(this);
        this.searchDecoration.setKeys(this.searchKeys);
        this.searchDecoration.setmTitleHeight((int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        this.rvSearch.addItemDecoration(this.searchDecoration);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.rvSearch.setLayoutManager(linearLayoutManager);
        this.searchAdapter = new SearchCountryNumAdapter(this);
        this.searchAdapter.setPosKey(this.searchKeys);
        this.searchAdapter.setOnItemClickListener(this);
        this.rvSearch.setAdapter(this.searchAdapter);
        this.rvSearch.setHasFixedSize(true);
        this.searchAdapter.setData(this.searchList);
    }

    private void setEtGravity(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.etSeatch.getLayoutParams();
        layoutParams.gravity = i;
        if (i == 17) {
            layoutParams.width = -2;
        } else {
            layoutParams.width = -1;
        }
        this.etSeatch.setLayoutParams(layoutParams);
    }

    @Override // com.seven.movie.user.mvp.adapter.SearchCountryNumAdapter.OnItemClickListener
    public void OnItemClickListener(String str) {
        EventBus.getDefault().post(str, EventBusHub.COUNTRY_NUM);
        finish();
    }

    @Override // com.seven.movie.commonres.widget.FloatingItemDecoration.onScrollListener
    public void onScrollPos(String str) {
        this.sidrbar.setChoose(this.postions.get(str).intValue());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (ComUtils.isSoftShowing(this)) {
            ComUtils.hideSoftKeyboard(this, this.etSeatch);
            this.etSeatch.clearFocus();
        }
        super.onBackPressed();
    }
}

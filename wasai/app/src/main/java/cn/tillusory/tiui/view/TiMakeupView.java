package cn.tillusory.tiui.view;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiBlusherAdapter;
import cn.tillusory.tiui.adapter.TiEyeBrowAdapter;
import cn.tillusory.tiui.adapter.TiEyeShadowAdapter;
import cn.tillusory.tiui.adapter.TiEyelashAdapter;
import cn.tillusory.tiui.adapter.TiLipGlossAdapter;
import cn.tillusory.tiui.custom.DrawableTextView;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiMakeupConfig;
import cn.tillusory.tiui.model.TiMakeupText;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiMakeupView extends LinearLayout {
    private static final int MODE_BLUSHER = 1;
    private static final int MODE_EYEBROW = 4;
    private static final int MODE_EYELASH = 2;
    private static final int MODE_EYELINE = 16;
    private static final int MODE_EYESHADOW = 8;
    private static final int MODE_LIP_GLOSS = 32;
    private TiBlusherAdapter blusherAdapter;
    private TiEyeBrowAdapter eyeBrowAdapter;
    private TiLipGlossAdapter eyeLineAdapter;
    private TiEyeShadowAdapter eyeShadowAdapter;
    private TiEyelashAdapter eyelashAdapter;
    private TiLipGlossAdapter lipGlossAdapter;
    private DrawableTextView tiBtnNone;
    private ImageView tiMakeupBackIV;
    private RecyclerView tiMakeupRV;
    private View tiMakeupRoot;
    private TextView tiMakeupTV;
    private int tiMakeupMode = 1;
    private List<TiMakeupConfig.TiMakeup> blusherList = new ArrayList();
    private List<TiMakeupConfig.TiMakeup> eyelashList = new ArrayList();
    private List<TiMakeupConfig.TiMakeup> eyebrowList = new ArrayList();
    private List<TiMakeupConfig.TiMakeup> eyeshadowList = new ArrayList();
    private List<TiMakeupConfig.TiMakeup> eyelineList = new ArrayList();
    private List<TiMakeupConfig.TiMakeup> lipGlossList = new ArrayList();
    private List<TiMakeupText> blusherTextList = new ArrayList();
    private List<TiMakeupText> eyelashTextList = new ArrayList();
    private List<TiMakeupText> eyebrowTextList = new ArrayList();
    private List<TiMakeupText> eyeshadowTextList = new ArrayList();
    private List<TiMakeupText> eyelineTextList = new ArrayList();
    private List<TiMakeupText> lipGlossTextList = new ArrayList();

    public TiMakeupView(Context context) {
        super(context);
    }

    public TiMakeupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TiMakeupView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TiMakeupView init() {
        RxBus.get().register(this);
        initView();
        initData();
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RxBus.get().unregister(this);
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C1559R.C1562layout.layout_ti_makeup, this);
        this.tiMakeupRoot = findViewById(C1559R.C1561id.tiMakeupRoot);
        this.tiMakeupBackIV = (ImageView) findViewById(C1559R.C1561id.tiMakeupBackIV);
        this.tiMakeupTV = (TextView) findViewById(C1559R.C1561id.tiMakeupTV);
        this.tiBtnNone = (DrawableTextView) findViewById(C1559R.C1561id.tiBtnNone);
        this.tiMakeupRV = (RecyclerView) findViewById(C1559R.C1561id.tiMakeupRV);
    }

    private void initData() {
        this.tiMakeupBackIV.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiMakeupView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RxBus.get().post(RxBusAction.ACTION_MAKEUP_BACK);
            }
        });
        this.tiBtnNone.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiMakeupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!TiMakeupView.this.tiBtnNone.isSelected()) {
                    TiMakeupView.this.tiBtnNone.setSelected(true);
                    int i = TiMakeupView.this.tiMakeupMode;
                    if (i == 4) {
                        RxBus.get().post(RxBusAction.ACTION_EYEBROW, "");
                        TiMakeupView.this.eyeBrowAdapter.setSelectedPosition(-1);
                    } else if (i == 8) {
                        RxBus.get().post(RxBusAction.ACTION_EYESHADOW, "");
                        TiMakeupView.this.eyeShadowAdapter.setSelectedPosition(-1);
                    } else if (i == 16) {
                        RxBus.get().post(RxBusAction.ACTION_EYELINE, "");
                        TiMakeupView.this.eyeLineAdapter.setSelectedPosition(-1);
                    } else if (i != 32) {
                        switch (i) {
                            case 1:
                                RxBus.get().post(RxBusAction.ACTION_BLUSHER, "");
                                TiMakeupView.this.blusherAdapter.setSelectedPosition(-1);
                                return;
                            case 2:
                                RxBus.get().post(RxBusAction.ACTION_EYELASH, "");
                                TiMakeupView.this.eyelashAdapter.setSelectedPosition(-1);
                                return;
                            default:
                                return;
                        }
                    } else {
                        RxBus.get().post(RxBusAction.ACTION_LIP_GLOSS, "");
                        TiMakeupView.this.lipGlossAdapter.setSelectedPosition(-1);
                    }
                }
            }
        });
        this.blusherList.clear();
        this.blusherList.addAll(TiConfigTools.getInstance().getMakeupsWithType("blusher"));
        this.blusherTextList.clear();
        this.blusherTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(1, 7));
        this.blusherAdapter = new TiBlusherAdapter(this.blusherList, this.blusherTextList);
        this.eyelashList.clear();
        this.eyelashList.addAll(TiConfigTools.getInstance().getMakeupsWithType("eyelash"));
        this.eyelashTextList.clear();
        this.eyelashTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(13, 19));
        this.eyelashAdapter = new TiEyelashAdapter(this.eyelashList, this.eyelashTextList);
        this.eyebrowList.clear();
        this.eyebrowList.addAll(TiConfigTools.getInstance().getMakeupsWithType("eyebrow"));
        this.eyebrowTextList.clear();
        this.eyebrowTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(7, 13));
        this.eyeBrowAdapter = new TiEyeBrowAdapter(this.eyebrowList, this.eyebrowTextList);
        this.eyeshadowList.clear();
        this.eyeshadowList.addAll(TiConfigTools.getInstance().getMakeupsWithType("eyeshadow"));
        this.eyeshadowTextList.clear();
        this.eyeshadowTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(19, 25));
        this.eyeShadowAdapter = new TiEyeShadowAdapter(this.eyeshadowList, this.eyeshadowTextList);
        this.eyelineList.clear();
        this.eyelineList.addAll(TiConfigTools.getInstance().getMakeupsWithType("eyeline"));
        this.eyelineTextList.clear();
        this.eyelineTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(25, 32));
        this.eyeLineAdapter = new TiLipGlossAdapter(this.eyelineList, this.eyelineTextList);
        this.lipGlossList.clear();
        this.lipGlossList.addAll(TiConfigTools.getInstance().getMakeupsWithType("lipgloss"));
        this.lipGlossTextList.clear();
        this.lipGlossTextList.addAll(Arrays.asList(TiMakeupText.values()).subList(32, 38));
        this.lipGlossAdapter = new TiLipGlossAdapter(this.lipGlossList, this.lipGlossTextList);
        this.tiMakeupRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    }

    public void changeViewByRatio(boolean z) {
        if (z) {
            this.tiMakeupRoot.setBackgroundColor(getResources().getColor(C1559R.color.ti_bg_cute));
            this.tiMakeupTV.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiBtnNone.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_none_makeup_full));
            this.tiBtnNone.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_full));
            this.tiMakeupBackIV.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_white);
            return;
        }
        this.tiMakeupRoot.setBackgroundColor(getResources().getColor(C1559R.color.white));
        this.tiMakeupTV.setTextColor(getResources().getColor(C1559R.color.ti_unselected));
        this.tiBtnNone.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_none_makeup));
        this.tiBtnNone.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_not_full));
        this.tiMakeupBackIV.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_black);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void selectMakeup(String str) {
        char c;
        boolean z = false;
        switch (str.hashCode()) {
            case -1157079360:
                if (str.equals(RxBusAction.ACTION_EYEBROW)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1156797678:
                if (str.equals(RxBusAction.ACTION_EYELASH)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1156790148:
                if (str.equals(RxBusAction.ACTION_EYELINE)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 118470788:
                if (str.equals(RxBusAction.ACTION_BLUSHER)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 553421909:
                if (str.equals(RxBusAction.ACTION_LIP_GLOSS)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 920292264:
                if (str.equals(RxBusAction.ACTION_EYESHADOW)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                DrawableTextView drawableTextView = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_BLUSHER == -1) {
                    z = true;
                }
                drawableTextView.setSelected(z);
                this.tiMakeupMode = 1;
                this.tiMakeupTV.setText(C1559R.string.blusher);
                this.tiMakeupRV.setAdapter(this.blusherAdapter);
                return;
            case 1:
                DrawableTextView drawableTextView2 = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_EYELASH == -1) {
                    z = true;
                }
                drawableTextView2.setSelected(z);
                this.tiMakeupMode = 2;
                this.tiMakeupTV.setText(C1559R.string.eyelash);
                this.tiMakeupRV.setAdapter(this.eyelashAdapter);
                return;
            case 2:
                DrawableTextView drawableTextView3 = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_EYEBROW == -1) {
                    z = true;
                }
                drawableTextView3.setSelected(z);
                this.tiMakeupMode = 4;
                this.tiMakeupTV.setText(C1559R.string.eyebrow);
                this.tiMakeupRV.setAdapter(this.eyeBrowAdapter);
                return;
            case 3:
                DrawableTextView drawableTextView4 = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_EYESHADOW == -1) {
                    z = true;
                }
                drawableTextView4.setSelected(z);
                this.tiMakeupMode = 8;
                this.tiMakeupTV.setText(C1559R.string.eyeshadow);
                this.tiMakeupRV.setAdapter(this.eyeShadowAdapter);
                return;
            case 4:
                DrawableTextView drawableTextView5 = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_EYELINE == -1) {
                    z = true;
                }
                drawableTextView5.setSelected(z);
                this.tiMakeupMode = 16;
                this.tiMakeupTV.setText(C1559R.string.eyeline);
                this.tiMakeupRV.setAdapter(this.eyeLineAdapter);
                return;
            case 5:
                DrawableTextView drawableTextView6 = this.tiBtnNone;
                if (TiSelectedPosition.POSITION_EYELINE == -1) {
                    z = true;
                }
                drawableTextView6.setSelected(z);
                this.tiMakeupMode = 32;
                this.tiMakeupTV.setText(C1559R.string.lip_gloss);
                this.tiMakeupRV.setAdapter(this.lipGlossAdapter);
                return;
            default:
                return;
        }
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_BLUSHER), @Tag(RxBusAction.ACTION_EYELASH), @Tag(RxBusAction.ACTION_EYEBROW), @Tag(RxBusAction.ACTION_EYESHADOW), @Tag(RxBusAction.ACTION_EYELINE), @Tag(RxBusAction.ACTION_LIP_GLOSS)}, thread = EventThread.MAIN_THREAD)
    public void busAllMakeup(String str) {
        if (!str.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName()) && this.tiBtnNone.isSelected()) {
            this.tiBtnNone.setSelected(false);
        }
    }
}

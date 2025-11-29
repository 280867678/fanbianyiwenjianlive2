package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiDistortionAdapter;
import cn.tillusory.tiui.model.TiDistortion;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiDistortionFragment extends LazyFragment {
    private List<TiDistortion> distortionList = new ArrayList();
    private RecyclerView tiDistortionRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiDistortionRV = new RecyclerView(getContext());
        this.tiDistortionRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiDistortionRV);
        this.distortionList.clear();
        this.distortionList.addAll(Arrays.asList(TiDistortion.values()));
        TiDistortionAdapter tiDistortionAdapter = new TiDistortionAdapter(this.distortionList);
        this.tiDistortionRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiDistortionRV.setAdapter(tiDistortionAdapter);
    }
}

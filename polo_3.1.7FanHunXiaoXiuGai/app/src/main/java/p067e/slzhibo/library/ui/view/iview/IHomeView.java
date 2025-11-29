package p067e.slzhibo.library.ui.view.iview;

import com.slzhibo.library.model.LabelEntity;
import java.util.List;
import p067e.slzhibo.library.base.BaseView;

/* renamed from: e.t.a.h.f.g.y */
/* loaded from: classes2.dex */
public interface IHomeView extends BaseView {
    void onTagListFail();

    void onTagListSuccess(List<LabelEntity> list);
}

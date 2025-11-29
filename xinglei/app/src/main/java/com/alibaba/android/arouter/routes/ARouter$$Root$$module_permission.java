package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Root$$module_permission implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(XEditor.NODE_PREMISSION, ARouter$$Group$$permission.class);
    }
}

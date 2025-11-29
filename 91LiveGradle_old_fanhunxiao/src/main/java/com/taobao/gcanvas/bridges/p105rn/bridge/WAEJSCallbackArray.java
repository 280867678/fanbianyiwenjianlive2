package com.taobao.gcanvas.bridges.p105rn.bridge;

import com.taobao.gcanvas.bridges.spec.bridge.IJSCallbackArray;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.taobao.gcanvas.bridges.rn.bridge.WAEJSCallbackArray */
public class WAEJSCallbackArray implements IJSCallbackArray {
    private List mArray = new ArrayList();

    public List getArray() {
        return this.mArray;
    }
}

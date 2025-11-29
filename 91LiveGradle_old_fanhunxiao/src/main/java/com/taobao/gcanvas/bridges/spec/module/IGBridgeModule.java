package com.taobao.gcanvas.bridges.spec.module;

public interface IGBridgeModule<JSCallback> {

    public enum ContextType {
        _2D(0),
        _3D(1);
        
        private int value;

        private ContextType(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }
}

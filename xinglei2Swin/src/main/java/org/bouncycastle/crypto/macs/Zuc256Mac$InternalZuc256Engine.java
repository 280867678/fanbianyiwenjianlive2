package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.engines.Zuc256CoreEngine;

class Zuc256Mac$InternalZuc256Engine extends Zuc256CoreEngine {
    public Zuc256Mac$InternalZuc256Engine(int i) {
        super(i);
    }

    int createKeyStreamWord() {
        return super.makeKeyStreamWord();
    }
}

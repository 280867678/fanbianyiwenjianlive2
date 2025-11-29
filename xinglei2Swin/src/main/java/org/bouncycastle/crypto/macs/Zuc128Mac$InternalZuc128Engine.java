package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.engines.Zuc128CoreEngine;

class Zuc128Mac$InternalZuc128Engine extends Zuc128CoreEngine {
    private Zuc128Mac$InternalZuc128Engine() {
    }

    int createKeyStreamWord() {
        return super.makeKeyStreamWord();
    }
}

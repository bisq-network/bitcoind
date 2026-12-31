/*
 * This file is part of Bisq.
 *
 * Bisq is free software: you can redistribute it and/or modify it
 * under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or (at
 * your option) any later version.
 *
 * Bisq is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with Bisq. If not, see <http://www.gnu.org/licenses/>.
 */

package bisq.wallets.bitcoind.rpc.calls;

import bisq.wallets.json_rpc.reponses.JsonRpcStringResponse;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

class BitcoindGetBlockHashRpcCallTest {
    private final BitcoindGetBlockHashRpcCall rpcCall =
            new BitcoindGetBlockHashRpcCall(new BitcoindGetBlockHashRpcCall.Request(966503));

    @Test
    void acceptsBlockHash() throws IOException {
        JsonRpcStringResponse response = parse("""
                {"result":"00000000000000000001d3a2b1f1e9ad6c1e1b5f4c4f1c5a6d1e1b5f4c4f1c5a","error":null,"id":"curltest"}
                """);

        assertThat(rpcCall.isResponseValid(response)).isTrue();
    }

    @Test
    void rejectsNullBlockHash() throws IOException {
        JsonRpcStringResponse response = parse("""
                {"result":null,"error":null,"id":"curltest"}
                """);

        assertThat(rpcCall.isResponseValid(response)).isFalse();
    }

    private JsonRpcStringResponse parse(String json) throws IOException {
        return rpcCall.getJsonAdapter().fromJson(json);
    }
}

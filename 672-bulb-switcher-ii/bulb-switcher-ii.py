class Solution:
    def countBits(self, n: int) -> int:
        cnt = 0

        while n > 0:
            if n & 1:
                cnt += 1

            n >>= 1

        return cnt

    def flipLights(self, n: int, presses: int) -> int:
        n = min(n, 3)
        st = set()

        for mask in range(16):
            cnt = self.countBits(mask)

            # Check whether exactly presses are possible
            if cnt > presses or (presses - cnt) % 2 != 0:
                continue

            state = 0

            for i in range(1, n + 1):
                bulb = 1

                # Button 1: Flip all bulbs
                if mask & 1:
                    bulb ^= 1

                # Button 2: Flip even bulbs
                if (mask & 2) and i % 2 == 0:
                    bulb ^= 1

                # Button 3: Flip odd bulbs
                if (mask & 4) and i % 2 == 1:
                    bulb ^= 1

                # Button 4: Flip bulbs at positions 3k + 1
                if (mask & 8) and i % 3 == 1:
                    bulb ^= 1

                # Encode the bulb configuration
                state = (state << 1) | bulb

            # Store unique configurations
            st.add(state)

        return len(st)
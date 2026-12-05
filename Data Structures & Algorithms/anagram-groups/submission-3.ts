class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs: string[]): string[][] {
        
        let map = new Map();

        for (let i = 0; i < strs.length; i++){
            
            const sorted = strs[i].split("").sort().join("");

            if (!map.has(sorted)) {
                map.set(sorted, []);
            }               

            map.get(sorted).push(strs[i]); //modify
            
        }

        let res = []

        for (let [k,v] of map){
            res.push(v)
        }

        return res

    }
}

/*  Alexei Ross
    Santa’s Naughty or Nice List: Bloom Filter Implementation
    COP3503 Computer Science 2
    BloomFilter.java
*/

public class OriginalBloomFilter 
{
    private boolean[] bloomFilter;

    // Constructor allocates memory to bloomFilter
    public OriginalBloomFilter(int size) 
    {
        bloomFilter = new boolean[size];
        for (int i = 0; i < size; i++)
        {
            bloomFilter[i] = false;
        }
    }

    // This is a HashKey limited to bloomFilter length
    private int firstHashKey(int childID)
    {
        return (int)(((31L*childID+17) % 1000003) % this.bloomFilter.length);
    }

    // This is a HashKey limited to bloomFilter length
    private int secondHashKey(int childID)
    { 
        return (int)(((37L*(childID%1000033)*(childID%1000033)+19L*childID+23) % 1000033) % this.bloomFilter.length);
    }

    // This is a HashKey limited to bloomFilter length
    private int thirdHashKey(int childID)
    {
        return (int)(((41L*(childID/10L)) + (13L*(childID%10)+7)) % this.bloomFilter.length);
    }

    // Add an element to the bloomFilter
    public void add(int childID)
    {
        this.bloomFilter[firstHashKey(childID)] = true;
        this.bloomFilter[secondHashKey(childID)] = true;
        this.bloomFilter[thirdHashKey(childID)] = true;
    }

    // Check bloomFilter contains childID
    public boolean mightContain(int childID)
    {
        return bloomFilter[firstHashKey(childID)] == true &&
                bloomFilter[secondHashKey(childID)] == true &&
                bloomFilter[thirdHashKey(childID)] == true;
    }

    // Return the number of bits set to true in bloomFilter
    public int countSetBits()
    {
        int setBitCnt = 0;
        for (int i = 0; i < this.bloomFilter.length ; i++)
        {
            if (this.bloomFilter[i])
            {
                setBitCnt++;
            }
        }
        return setBitCnt;
    }

    // Return the ratio of the bloomFilter being used
    public double fillRatio()
    {
        int setBitCnt = 0;
        for (int i = 0; i < this.bloomFilter.length ; i++)
        {
            if (this.bloomFilter[i])
            {
                setBitCnt++;
            }
        }
        return (double)setBitCnt / this.bloomFilter.length;
    }

    // Set all bloomFilter bits to false
    public void clear()
    {
        for (int i = 0; i < this.bloomFilter.length; i++)
        {
            bloomFilter[i] = false;
        }
    }

    // Merge this.bloomFilter with the other bloom filter
    public void merge(OriginalBloomFilter other)
    {
        if (this.bloomFilter.length != other.bloomFilter.length)
        {
            throw new IllegalArgumentException();
        }

        for (int i = 0; i < this.bloomFilter.length; i++)
        {
            if (this.bloomFilter[i] == false && other.bloomFilter[i] == true)
            {
                this.bloomFilter[i] = true;
            }
        }
    }
}